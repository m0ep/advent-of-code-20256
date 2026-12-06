package de.florianm.aoc2026;

import de.florianm.aoc2026.template.Day;
import de.florianm.aoc2026.utils.CharMap;
import de.florianm.aoc2026.utils.Pair;
import de.florianm.aoc2026.utils.Pos2i;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Day03 implements Day<Long> {

	private final CharMap map;

	public Day03(CharMap map) {
		this.map = map;
	}

	@Override
	public Long part1() throws Exception {

		List<Pos2i> possibleCorners = map.positionsOf('#');

		Map<Pos2i, Pair<Set<Pos2i>>> adjMtr = new HashMap<>();

		for (Pos2i start : possibleCorners) {
			Set<Pos2i> horz = new HashSet<>();
			Set<Pos2i> vert = new HashSet<>();
			adjMtr.put(start, Pair.of(horz, vert));

			for (Pos2i target : possibleCorners) {
				if (start.equals(target)) {
					continue;
				}

				if (start.x() == target.x() && start.y() < target.y()) {
					horz.add(target);
				} else if (start.x() < target.x() && start.y() == target.y()) {
					vert.add(target);
				}
			}
		}


		long rects = 0;
		for (Map.Entry<Pos2i, Pair<Set<Pos2i>>> entry : adjMtr.entrySet()) {
			Pos2i start = entry.getKey();
			Pair<Set<Pos2i>> adj = entry.getValue();


			Set<Pos2i> startHorz = adj.left();
			Set<Pos2i> startVert = adj.right();
			if (startHorz.isEmpty() && startVert.isEmpty()) {
				continue;
			}

			for (Pos2i horz : startHorz) {
				Set<Pos2i> horzVert = adjMtr.get(horz).right();
				if (horzVert.isEmpty()) continue;

				for (Pos2i vert : startVert) {
					Set<Pos2i> vertHorz = adjMtr.get(vert).left();

					Set<Pos2i> intersect = new HashSet<>(horzVert);
					intersect.retainAll(vertHorz);

					for (Pos2i target : intersect) {
						if (target.x() - start.x() == target.y() - start.y()) {
							rects++;
						}
					}
				}
			}
		}

		return rects;
	}

	@Override
	public Long part2() throws Exception {

		List<Pos2i> possibleCorners = map.positionsOf('#');

		Map<Pos2i, Map<Integer, Set<Pos2i>>> graph = new HashMap<>();
		for (Pos2i source : possibleCorners) {
			Map<Integer, Set<Pos2i>> sourceWork = new HashMap<>();
			for (Pos2i target : possibleCorners) {
				if (source == target) {
					continue;
				}

				int dist = Pos2i.manhattanDist(source, target);
				Set<Pos2i> neighbors = sourceWork.computeIfAbsent(dist, HashSet::new);
				neighbors.add(target);
			}

			Map<Integer, Set<Pos2i>> sourceResult = sourceWork.entrySet()
					.stream()
					.filter(e -> 1 < e.getValue().size())
					.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
			graph.put(source, sourceResult);
		}

		List<List<Pos2i>> candidates = findSquares(graph);
		return (long) candidates.size();
	}

	private List<List<Pos2i>> findSquares(
			Map<Pos2i, Map<Integer, Set<Pos2i>>> graph
	) {
		List<List<Pos2i>> squares = new ArrayList<>();
		List<Pos2i> nodes = new ArrayList<>(graph.keySet());
		nodes.sort(Comparator.comparingInt(map::indexOf)); // sort by index

		Set<Pos2i> visited = new HashSet<>();
		List<Pos2i> currentPath = new ArrayList<>();

		for (Pos2i start : nodes) {
			visited.add(start);
			currentPath.add(start);

			Map<Integer, Set<Pos2i>> neighborsByWeight = graph.get(start);
			for (Integer distance : neighborsByWeight.keySet()) {
				dfs(graph, start, distance, start, 3, visited, currentPath, squares);
			}

			currentPath.removeLast();
			visited.remove(start);
		}

		return squares;
	}

	private void dfs(
			Map<Pos2i, Map<Integer, Set<Pos2i>>> graph,
			Pos2i startNode,
			int distance,
			Pos2i currentNode,
			int cornersLeft,
			Set<Pos2i> visited,
			List<Pos2i> currentPath,
			List<List<Pos2i>> squares
	) {
		Map<Integer, Set<Pos2i>> neighborsByWeight = graph.get(currentNode);
		Set<Pos2i> neighbors = neighborsByWeight.getOrDefault(distance, Set.of());

		if (0 == cornersLeft) {
			if (neighbors.contains(startNode)) {
				int indexA = map.indexOf(currentPath.get(1));
				int indexB = map.indexOf(currentPath.getLast());

				if(indexA < indexB && isSquare(currentPath)) {
					squares.add(new ArrayList<>(currentPath));
				}
			}
			return;
		}

		for (Pos2i neighbor : neighbors) {
			if (map.indexOf(neighbor) > map.indexOf(startNode) && !visited.contains(neighbor)) {
				visited.add(neighbor);
				currentPath.add(neighbor);

				dfs(
						graph,
						startNode,
						distance,
						neighbor,
						cornersLeft - 1,
						visited,
						currentPath,
						squares
				);

				currentPath.removeLast();
				visited.remove(neighbor);
			}
		}
	}

	private boolean isSquare(List<Pos2i> value){
		if(4 != value.size()){
			throw new IllegalArgumentException();
		}

		// check sides
		int a = Pos2i.sqrtDist(value.get(0), value.get(1));
		int b = Pos2i.sqrtDist(value.get(1), value.get(2));
		int c = Pos2i.sqrtDist(value.get(2), value.get(3));
		int d = Pos2i.sqrtDist(value.get(3), value.get(0));

		// check diagonals
		int e = Pos2i.sqrtDist(value.get(0), value.get(2));
		int f = Pos2i.sqrtDist(value.get(1), value.get(3));

		return a > 0 && a == b && b == c && c == d &&  e == f && (a * 2) == e;
	}
}

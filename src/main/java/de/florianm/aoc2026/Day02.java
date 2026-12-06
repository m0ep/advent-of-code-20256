package de.florianm.aoc2026;

import com.sun.jdi.Value;
import de.florianm.aoc2026.template.Day;
import de.florianm.aoc2026.utils.LineIterator;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day02 implements Day<List<Long>> {

	public static final char[] PATTERN = "roygbv".toCharArray();

	private final LineIterator lineIterator;

	public Day02(InputStream inputStream) {
		this.lineIterator = new LineIterator(inputStream);
	}

	@Override
	public List<Long> part1() throws Exception {
		Map<WaypointColor, Map<WaypointColor, Integer>> distannces = calcDistances();

		List<Long> result = new ArrayList<>();
		while(lineIterator.hasNext()){
			String line = lineIterator.next();

			long steps = 0;
			WaypointColor currentWaypoint = WaypointColor.from(PATTERN[0]);
			for (int i = 0; i < line.length(); i++) {
				WaypointColor nextWaypoint = WaypointColor.from(line.charAt(i));

				steps +=distannces.get(currentWaypoint).get(nextWaypoint);
				currentWaypoint = nextWaypoint;
			}

			result.add(steps);
		}

		return result;
	}

	private Map<WaypointColor, Map<WaypointColor, Integer>> calcDistances(){
		Map<WaypointColor, Map<WaypointColor, Integer>> result = new HashMap<>();
		int length = PATTERN.length;
		for (int i = 0; i < length; i++) {
			WaypointColor color = WaypointColor.fromOrThrow(PATTERN[i]);
			Map<WaypointColor, Integer> distances = result.computeIfAbsent(color, _ -> new HashMap<>());

			for(int j = 1; j <= length; j++){
				WaypointColor nextColor = WaypointColor.fromOrThrow(PATTERN[(i + j) % length]);
				distances.put(nextColor, j);
			}
		}

		return result;
	}

	@Override
	public List<Long> part2() throws Exception {
		Map<WaypointColor, Map<WaypointColor, Integer>> distances = calcDistances();

		List<Long> result = new ArrayList<>();
		while(lineIterator.hasNext()) {
			String line = lineIterator.next();
			Map<WaypointColor, Long> instructionPool = new HashMap<>();
			for (int i = 0; i < line.length(); i++) {
				WaypointColor color = WaypointColor.fromOrThrow(line.charAt(i));
				instructionPool.merge(color,1L, Long::sum);
			}

			long steps = 0;
			WaypointColor currentWaypoint = WaypointColor.from(PATTERN[0]);
			while(!instructionPool.isEmpty()) {
				Map<WaypointColor, Integer> possibleDistances = distances.get(currentWaypoint);

				WaypointColor nextWaypoint = null;
				int maxDistance = Integer.MIN_VALUE;
				for (Map.Entry<WaypointColor, Integer> entry : possibleDistances.entrySet()) {
					WaypointColor color = entry.getKey();
					Integer distance = entry.getValue();

					if(instructionPool.containsKey(color) && maxDistance < distance){
						nextWaypoint = color;
						maxDistance = distance;
					}
				}

				if(null != nextWaypoint){
					instructionPool.merge(nextWaypoint, 1L, (o, n) -> 1 == o ? null : o - n);
					currentWaypoint = nextWaypoint;
					steps += maxDistance;
				}
			}

			result.add(steps);
		}


		return result;
	}

	public enum WaypointColor {
		RED('r'),
		ORANGE('o'),
		YELLOW('y'),
		GREEN('g'),
		BLUE('b'),
		VIOLET('v'),
		// always be last
		UNKNOWN('_');

		private final char character;

		WaypointColor(char character) {
			this.character = character;
		}

		public char character() {
			return character;
		}

		public static WaypointColor from(char character){
			for (WaypointColor value : WaypointColor.values()) {
				if(value.character == character){
					return value;
				}
			}

			return UNKNOWN;
		}

		public static WaypointColor fromOrThrow(char character){
			WaypointColor result = from(character);
			if(UNKNOWN == result){
				throw new IllegalArgumentException();
			}

			return result;
		}
	}
}

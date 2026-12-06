package de.florianm.aoc2026.utils;

import java.util.ArrayList;
import java.util.List;

public class CharMap {

	private final int width;
	private final int height;
	public final char[][] map;

	public CharMap(char[][] map) {
		this.map = map;
		this.width = map.length;
		this.height = 0 < map.length ? map[0].length : 0;

		for (int i = 0; i < map.length; i++) {
			if(map[i].length != this.height){
				throw new IllegalArgumentException("map[" + i + "].length != " + this.height);
			}
		}
	}

	public int width() {
		return width;
	}

	public int height() {
		return height;
	}

	public char get(Pos2i pos){
		if(isInvalid(pos)){
			throw new IllegalArgumentException("Invalid position map[" + pos.x() + "][" + pos.y() + "]");
		}

		return this.map[pos.x()][pos.y()];
	}

	public void set(Pos2i pos, char c){
		if(isInvalid(pos)){
			throw new IllegalArgumentException("Invalid position map[" + pos.x() + "][" + pos.y() + "]");
		}

		this.map[pos.x()][pos.y()] = c;
	}

	public boolean isValid(Pos2i pos) {
		return 0 <= pos.x() && pos.x() < width
				&& 0 <= pos.y() && pos.y() < height;
	}

	public List<Pos2i> positionsOf(char c){
		List<Pos2i> result = new ArrayList<>();
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				if(c == map[x][y]){
					result.add(new Pos2i(x, y));
				}
			}
		}

		return result;
	}

	public boolean isInvalid(Pos2i pos){
		return !isValid(pos);
	}

	public int indexOf(Pos2i pos){
		if(isInvalid(pos)){
			throw new IllegalArgumentException();
		}

		return pos.y() * width + pos.x();
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				sb.append(map[x][y]);
			}

			sb.append('\n');
		}

		return sb.toString().trim();
	}
}

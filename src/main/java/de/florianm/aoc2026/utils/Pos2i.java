package de.florianm.aoc2026.utils;

public class Pos2i {
	public static Pos2i of(int x, int y){
		return new Pos2i(x, y);
	}

	private final int x;
	private final int y;

	public Pos2i(
			int x,
			int y
	) {
		this.x = x;
		this.y = y;
	}

	public int x() {
		return x;
	}

	public int y() {
		return y;
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;

		Pos2i pos2i = (Pos2i) o;
		return x == pos2i.x && y == pos2i.y;
	}

	@Override
	public int hashCode() {
		int result = x;
		result = 31 * result + y;
		return result;
	}

	@Override
	public String toString() {
		return "(" + x + ", " + y + ")";
	}

	public static int sqrtDist(Pos2i a, Pos2i b){
		return Math.powExact((a.x - b.x), 2) +
				Math.powExact((a.y - b.y), 2);
	}

	public static double dist(Pos2i a, Pos2i b){
		return Math.sqrt(sqrtDist(a, b));
	}

	public static int manhattanDist(Pos2i a, Pos2i b){
		return Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
	}
}

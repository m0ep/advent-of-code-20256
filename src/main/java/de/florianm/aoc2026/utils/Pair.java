package de.florianm.aoc2026.utils;

import java.util.Objects;

public class Pair<T> {

	public static <T> Pair<T> of(T l, T r){
		return new Pair<>(l, r);
	}

	private final T left;
	private final T right;

	private Pair(
			T left,
			T right
	) {
		this.left = left;
		this.right = right;
	}

	public T left() {
		return left;
	}

	public T right() {
		return right;
	}

	public T key(){
		return left;
	}

	public T value(){
		return right;
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;

		Pair<?> pair = (Pair<?>) o;
		return Objects.equals(left, pair.left)
				&& Objects.equals(right, pair.right);
	}

	@Override
	public int hashCode() {
		int result = Objects.hashCode(left);
		result = 31 * result + Objects.hashCode(right);
		return result;
	}

	@Override
	public String toString() {
		return "{r:" + right + ", l=" + left + '}';
	}
}

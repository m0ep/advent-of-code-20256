package de.florianm.aoc2026.utils;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

class Pos2iTest {

	static Stream<Arguments> distTest(){
		return Stream.of(
				Arguments.of(Pos2i.of(1,0), Pos2i.of(4,1)),
				Arguments.of(Pos2i.of(4,1), Pos2i.of(3,4)),
				Arguments.of(Pos2i.of(0,3), Pos2i.of(3,4)),
				Arguments.of(Pos2i.of(1,0), Pos2i.of(0,3))
		);
	}

	@ParameterizedTest
	@MethodSource("distTest")
	void sqrtDist(Pos2i a, Pos2i b) {
		System.out.println("sqrtDist(" + a + ", " + b + ") = " + Pos2i.sqrtDist(a, b));
	}

	@ParameterizedTest
	@MethodSource("distTest")
	void dist(Pos2i a, Pos2i b) {
		System.out.println("dist(" + a + ", " + b + ") = " + Pos2i.dist(a, b));
	}

	@ParameterizedTest
	@MethodSource("distTest")
	void manhattanDist(Pos2i a, Pos2i b) {
		System.out.println("manhattanDist(" + a + ", " + b + ") = " + Pos2i.manhattanDist(a, b));
	}
}
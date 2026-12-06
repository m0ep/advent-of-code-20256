package de.florianm.aoc2026;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("day01")
class Day01Test {
	@Test
	void examplePart1() throws Exception {
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("de/florianm/aoc2026/day01/example01.txt");

		try(inputStream) {
			Day01 uut = new Day01(inputStream);
			Long actual = uut.part1();
			assertEquals(186276, actual);
		}
	}


	@Test
	void realPart1() throws Exception {
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("de/florianm/aoc2026/day01/input01.txt");

		try(inputStream) {
			Day01 uut = new Day01(inputStream);
			Long actual = uut.part1();
			System.out.println("Result Day01 Part1: " + actual);
		}
	}

	@Test
	void examplePart2() throws Exception {
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("de/florianm/aoc2026/day01/example01.txt");

		try(inputStream) {
			Day01 uut = new Day01(inputStream);
			Long actual = uut.part2();
			assertEquals(193050L, actual);
		}
	}

	@Test
	void realPart2() throws Exception {
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("de/florianm/aoc2026/day01/input01.txt");

		try(inputStream) {
			Day01 uut = new Day01(inputStream);
			Long actual = uut.part2();
			System.out.println("Result Day01 Part1: " + actual);
		}
	}
}
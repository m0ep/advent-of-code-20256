package de.florianm.aoc2026.day01;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

@Tag("day02")
class Day01MainTest {
	@Test
	@Order(0)
	void examplePart1() throws IOException {
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("de/florianm/aoc2026/day01/example01.txt");

		try(inputStream) {
			Day01Main uut = new Day01Main(inputStream);
			long actual = uut.part1();
			assertEquals(186276, actual);
		}
	}


	@Test
	@Order(1)
	void realPart1() throws IOException {
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("de/florianm/aoc2026/day01/input01.txt");

		try(inputStream) {
			Day01Main uut = new Day01Main(inputStream);
			long actual = uut.part1();
			System.out.println("Result Day01 Part1: " + actual);
		}
	}

	@Test
	@Order(2)
	void examplePart2() throws IOException {
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("de/florianm/aoc2026/day01/example01.txt");

		try(inputStream) {
			Day01Main uut = new Day01Main(inputStream);
			long actual = uut.part2();
			assertEquals(193050L, actual);
		}
	}

	@Test
	@Order(3)
	void realPart2() throws IOException {
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("de/florianm/aoc2026/day01/input01.txt");

		try(inputStream) {
			Day01Main uut = new Day01Main(inputStream);
			long actual = uut.part2();
			System.out.println("Result Day01 Part1: " + actual);
		}
	}
}
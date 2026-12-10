package de.florianm.aoc2026;

import de.florianm.aoc2026.tests.DayTest;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("day04")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class Day04Test extends DayTest {
	@Test
	@Order(1)
	void examplePart1() throws Exception {
		InputStream inputStream = openFile("de/florianm/aoc2026/day04/example01.txt");

		Day04 uut = new Day04(inputStream);
		long actual = uut.part1();
		assertEquals(16, actual);
	}


	@Test
	@Order(2)
	void realPart1() throws Exception {
		InputStream inputStream = openFile("de/florianm/aoc2026/day04/input01.txt");

		Day04 uut = new Day04(inputStream);
		long actual = uut.part1();
		System.out.println("Result Day04 Part1: " + actual);
	}

	@Test
	@Order(3)
	void examplePart2() throws Exception {
		InputStream inputStream = openFile("de/florianm/aoc2026/day04/example02.txt");

		Day04 uut = new Day04(inputStream);
		long actual = uut.part2();
		assertEquals(16, actual);
	}

	@Test
	@Order(4)
	void realPart2() throws Exception {
		InputStream inputStream = openFile("de/florianm/aoc2026/day04/input02.txt");

		Day04 uut = new Day04(inputStream);
		long actual = uut.part2();
		System.out.println("Result Day04 Part2: " + actual);
	}
}
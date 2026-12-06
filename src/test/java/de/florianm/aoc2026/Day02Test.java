package de.florianm.aoc2026;

import de.florianm.aoc2026.tests.DayTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Tag("day02")
class Day02Test extends DayTest {
	@Test
	void examplePart1() throws Exception {

		Day02 uut = new Day02(openFile("de/florianm/aoc2026/day02/example01.txt"));
		List<Long> actual = uut.part1();

		assertNotNull(actual);
		assertEquals(4, actual.size());
		assertEquals(16, actual.get(0));
		assertEquals(11, actual.get(1));
		assertEquals(30, actual.get(2));
		assertEquals(35, actual.get(3));
	}

	@Test
	void realPart1() throws Exception {
		Day02 uut = new Day02(openFile("de/florianm/aoc2026/day02/input01.txt"));
		List<Long> actual = uut.part1();

		assertNotNull(actual);
		assertEquals(1, actual.size());
		System.out.println("Result Day02 Part1: " + actual.getFirst());
	}

	@Test
	void examplePart2() throws Exception {
		Day02 uut = new Day02(openFile("de/florianm/aoc2026/day02/example02.txt"));
		List<Long> actual = uut.part2();

		assertNotNull(actual);
		assertEquals(4, actual.size());
		assertEquals(32, actual.get(0));
		assertEquals(33, actual.get(1));
		assertEquals(55, actual.get(2));
		assertEquals(103, actual.get(3));
	}

	@Test
	void realPart2() throws Exception {
		Day02 uut = new Day02(openFile("de/florianm/aoc2026/day02/input01.txt"));
		List<Long> actual = uut.part2();

		assertNotNull(actual);
		assertEquals(1, actual.size());
		System.out.println("Result Day02 Part2: " + actual.getFirst());
	}
}
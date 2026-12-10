package de.florianm.aoc2026;

import de.florianm.aoc2026.tests.DayTest;
import de.florianm.aoc2026.utils.LineIterator;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("day05")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class Day05Test extends DayTest {
	@Test
	@Order(1)
	void examplePart1() throws Exception {
		try(InputStream inputStream = openFile("de/florianm/aoc2026/day05/example01.txt")) {

			Day05 uut = new Day05(new LineIterator(inputStream));
			long actual = uut.part1();
			assertEquals(4268, actual);
		}
	}

	@Test
	@Order(2)
	void realPart1() throws Exception {
		try(InputStream inputStream = openFile("de/florianm/aoc2026/day05/input01.txt")) {

			Day05 uut = new Day05(new LineIterator(inputStream));
			long actual = uut.part1();
			System.out.println("Result Day05 Part1: " + actual);
		}
	}

	@Test
	@Order(3)
	void examplePart2() throws Exception {
		try(InputStream inputStream = openFile("de/florianm/aoc2026/day05/example01.txt")) {

			Day05 uut = new Day05(new LineIterator(inputStream));
			long actual = uut.part2();
			assertEquals(35332647, actual);
		}
	}

	@Test
	@Order(4)
	void realPart2() throws Exception {
		try(InputStream inputStream = openFile("de/florianm/aoc2026/day05/input01.txt")) {

			Day05 uut = new Day05(new LineIterator(inputStream));
			long actual = uut.part2();
			System.out.println("Result Day05 Part2: " + actual);
		}
	}
}
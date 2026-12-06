package de.florianm.aoc2026;

import de.florianm.aoc2026.tests.DayTest;
import de.florianm.aoc2026.utils.CharMap;
import de.florianm.aoc2026.utils.LineIterator;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@Tag("day03")
class Day03Test extends DayTest {
	@Test
	void examplePart1() throws Exception {
		CharMapIterator iterator = new CharMapIterator(openFile("de/florianm/aoc2026/day03/example01.txt"));
		while(iterator.hasNext()) {
			CharMap map = iterator.next();
			int expected = iterator.expected();

			System.out.println("\n" + map);

			Day03 uut = new Day03(map);
			long actual = uut.part1();
			assertEquals(expected, actual);
			System.out.println("Result: " + actual + " expected: " + expected);
		}
	}

	@Test
	void realPart1() throws Exception {
		CharMapIterator iterator = new CharMapIterator(openFile("de/florianm/aoc2026/day03/input01.txt"));
		assertTrue(iterator.hasNext());

		Day03 uut = new Day03(iterator.next());
		long actual = uut.part1();
		assertNotEquals(0, actual);

		System.out.println("Result Day03 Part1: " + actual);
	}

	@Test
	void examplePart2() throws Exception {
		CharMapIterator iterator = new CharMapIterator(openFile("de/florianm/aoc2026/day03/example02.txt"));
		while(iterator.hasNext()) {
			CharMap map = iterator.next();
			int expected = iterator.expected();

			System.out.println("\n" + map);

			Day03 uut = new Day03(map);
			long actual = uut.part2();
			assertEquals(expected, actual);
			System.out.println("Result: " + actual + " expected: " + expected);
		}
	}

	@Test
	void realPart2() throws Exception {
		CharMapIterator iterator = new CharMapIterator(openFile("de/florianm/aoc2026/day03/input01.txt"));
		assertTrue(iterator.hasNext());

		Day03 uut = new Day03(iterator.next());
		long actual = uut.part2();
		assertNotEquals(0, actual);

		System.out.println("Result Day03 Part2: " + actual);
	}


	public static class CharMapIterator implements Iterator<CharMap> {
		private final LineIterator lineIterator;

		private int expected;
		private CharMap next;

		public CharMapIterator(InputStream inputStream) {
			this.lineIterator = new LineIterator(inputStream);
		}

		private CharMap readNext(){
			List<String> mapLines = new ArrayList<>();

			while(lineIterator.hasNext()){
				String line = lineIterator.next();
				if(line.isBlank()){
					break;
				} else if (line.startsWith("sq: ")){
					expected = Integer.parseInt(line.substring(4));
				} else {
					mapLines.add(line);
				}
			}

			if(mapLines.isEmpty()){
				this.next = null;
				return null;
			}

			int width = mapLines.getFirst().length();
			char[][] map = new char[width][mapLines.size()];
			for (int y = 0; y < mapLines.size(); y++) {
				String line = mapLines.get(y);
				for (int x = 0; x < line.length(); x++) {
					map[x][y] = line.charAt(x);
				}
			}

			this.next = new CharMap(map);
			return this.next;
		}

		@Override
		public boolean hasNext() {
			return null != next || null != readNext();
		}

		@Override
		public CharMap next() {
			if(!hasNext()){
				throw new IllegalStateException();
			}

			CharMap result = this.next;
			this.next = null;
			return result;
		}

		public int expected() {
			return expected;
		}
	}
}
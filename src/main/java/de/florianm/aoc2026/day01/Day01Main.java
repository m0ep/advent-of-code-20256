package de.florianm.aoc2026.day01;

import de.florianm.aoc2026.utils.LineIterator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Day01Main {

	private final InputStream inputStream;

	public Day01Main(InputStream inputStream) {
		this.inputStream = inputStream;
	}

	public long part1() throws IOException {
		Map<Long, Long> counter = new HashMap<>();
		LineIterator iter = new LineIterator(inputStream);
		while (iter.hasNext()){
			String line = iter.next();
			long value = Long.parseLong(line);

			long ctr = counter.getOrDefault(value, 0L);
			counter.put(value, ctr + 1);
		}

		return counter.entrySet().stream()
				.sorted(Comparator.<Map.Entry<Long, Long>>comparingLong(Map.Entry::getValue).reversed())
				.map(Map.Entry::getKey)
				.limit(3)
				.reduce((a,b) -> a * b)
				.orElseThrow();
	}

	public long part2() throws IOException{
		Map<Long, Long> counter = new HashMap<>();
		LineIterator iter = new LineIterator(inputStream);
		while (iter.hasNext()){
			String line = iter.next();
			long value = Long.parseLong(line);

			long ctr = counter.getOrDefault(value, 0L);
			counter.put(value, ctr + 1);
		}

		return counter.entrySet().stream()
				.sorted(Comparator.<Map.Entry<Long, Long>>comparingLong(Map.Entry::getValue))
				.map(Map.Entry::getKey)
				.limit(3)
				.reduce((a,b) -> a * b)
				.orElseThrow();
	}
}

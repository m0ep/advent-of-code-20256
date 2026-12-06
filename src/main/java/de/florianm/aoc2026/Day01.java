package de.florianm.aoc2026;

import de.florianm.aoc2026.template.Day;
import de.florianm.aoc2026.utils.LineIterator;

import java.io.InputStream;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Day01 implements Day<Long> {

	private final InputStream inputStream;

	public Day01(InputStream inputStream) {
		this.inputStream = inputStream;
	}

	@Override
	public Long part1() throws Exception {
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

	@Override
	public Long part2() throws Exception{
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

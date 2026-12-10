package de.florianm.aoc2026;

import de.florianm.aoc2026.template.Day;
import de.florianm.aoc2026.utils.LineIterator;

import java.awt.*;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class Day04 implements Day<Long> {

	private final LineIterator iterator;

	public Day04(InputStream inputStream) {
		this.iterator = new LineIterator(inputStream);
	}

	@Override
	public Long part1() throws Exception {
		long sum = 0;
		while (iterator.hasNext()) {
			String line = iterator.next();
			sum += checkLine(line);
		}

		return sum;
	}

	private long checkLine(
			String line
	){
		for (int p = 1; p <= line.length(); p++) {
			String pattern = "?".repeat(p);
			List<String> windows = new ArrayList<>();

			int numWindows = (line.length() / p);
			if(0 != line.length() % p){
				numWindows++;
			}

			for (int w = 0; w < numWindows; w++) {
				int start = w * p;
				int end = Math.min(start + p, line.length());
				if(start != end){
					String window = line.substring(start, end);
					windows.add(window);
				}
			}

			boolean foundPattern = true;
			for (String windowMerge : windows) {
				pattern = merge(pattern, windowMerge);

				boolean allMatches = true;
				for (String windowCheck : windows) {
					if(!checkSequence(windowCheck, pattern)){
						allMatches = false;
						break;
					}
				}

				if(!allMatches){
					foundPattern = false;
					break;
				}
			}

			if(foundPattern){
				return p;
			}
		}

		throw new RuntimeException();
	}

	private static String merge(
			String pattern,
			String window
	) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < pattern.length(); i++) {
			char p = pattern.charAt(i);

			if(i < window.length()) {
				char w = window.charAt(i);
				sb.append(w == '?' ? p : w);
			} else {
				sb.append(p);
			}
		}

		return sb.toString();
	}

	private boolean checkSequence(String barcode, String pattern){
		int barcodeLen = barcode.length();
		int patternLen = pattern.length();

		for (int i = 0; i < barcodeLen; i++) {
			char c = barcode.charAt(i);
			char p = pattern.charAt(i % patternLen);
			if('?' != c && '?' != p && c != p){
				return false;
			}
		}

		return true;
	}

	@Override
	public Long part2() throws Exception {
		return part1();
	}
}

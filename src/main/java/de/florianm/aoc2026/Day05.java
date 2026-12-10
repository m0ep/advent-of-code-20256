package de.florianm.aoc2026;

import de.florianm.aoc2026.template.Day;
import de.florianm.aoc2026.utils.LineIterator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day05 implements Day<Long> {
	private final LineIterator lineIterator;

	public Day05(LineIterator lineIterator) {
		this.lineIterator = lineIterator;
	}

	@Override
	public Long part1() throws Exception {
		assert lineIterator.hasNext();

		int value = 0;
		Map<Integer, List<Button>> results = new HashMap<>();
		results.put(value, List.of()); // no buttons pressed;

		int presses = 3;
		List<Button> buttons = parseButtons(lineIterator.next());
		for(int i = 0; i < presses; i++) {
			Map<Integer, List<Button>> changes= evaluateNextButtonPress(value, buttons, results);
			results.putAll(changes);
		}

		return (long) results.keySet().stream().mapToInt(v -> v).sum();
	}

	private List<Button> parseButtons(String value){
		String[] split = value.split(" ");
		assert 0 < split.length;

		List<Button> buttons = new ArrayList<>();
	    Pattern pattern = Pattern.compile("^\\[(?<l>\\d+)?(?<m>[^0-9\\]]+)?(?<r>\\d+)?]$");
	    for (String s : split) {
			Matcher matcher = pattern.matcher(s);
			if(matcher.matches()){
				String left = matcher.group("l");
				String mnemonic = matcher.group("m");
				String right = matcher.group("r");
				buttons.add(createButton(left, mnemonic, right));
			}
	    }

		return buttons;
    }

	private Button createButton(
			String left,
			String mnemonic,
			String right
	) {
		int a = -1;
		int b = -1;
		Operation op;

		if(null != left){
			if(null != right){
				a = Integer.parseInt(left);
				b = Integer.parseInt(right);
			} else {
				a = Integer.parseInt(left);
			}
		} else if(null != right) {
			a = Integer.parseInt(right);
		}

		if(null != mnemonic){
			op = switch (mnemonic) {
				case "*" -> Operation.MULTIPLY;
				case "/" -> Operation.DIVIDE;
				case "->" -> Operation.REPLACE;
				case "oct" -> Operation.OCTAL;
				case "bksp" -> Operation.BACKSPACE;
				default -> throw new RuntimeException("Unknown mnemonic: " + mnemonic);
			};
		} else {
			op = Operation.ADD;
		}

		return new Button(op, a, b);
	}

	private Map<Integer, List<Button>> evaluateNextButtonPress(
			int value,
			List<Button> buttons,
			Map<Integer, List<Button>> pastResults
	) {
		Map<Integer, List<Button>> changes = new HashMap<>();
		for (Map.Entry<Integer, List<Button>> entry : pastResults.entrySet()) {
			int exValue = entry.getKey();
			for (Button button : buttons) {
				int modValue = apply(exValue, button);
				if(modValue != value && !pastResults.containsKey(modValue)){
					List<Button> nextButtons = new ArrayList<>(entry.getValue());
					nextButtons.add(button);
					changes.put(modValue, nextButtons);
				}
			}
		}
		return changes;
	}

	private int apply(int value, Button button){
		int nextValue = value;
		switch (button.op){
			case ADD -> {
				nextValue = value * 10 + button.a;
			}
			case MULTIPLY -> {
				nextValue =  value * button.a;
			}
			case DIVIDE -> {
				nextValue =  value / button.a;
			}
			case REPLACE -> {
				String valueStr = Integer.toString(value);
				String term = Integer.toString(button.a);
				String replace = Integer.toString(button.b);

				StringBuilder sb = new StringBuilder();
				for (int i = 0; i < valueStr.length(); i++) {
					String wnd = valueStr.substring(i, i+term.length());
					if(wnd.equals(term)){
						sb.append(replace);
						i += term.length() -1;
					} else {
						sb.append(valueStr.charAt(i));
					}
				}

				nextValue =  Integer.parseInt(sb.toString());
			}
			case OCTAL -> {
				nextValue =  Integer.parseInt(Integer.toOctalString(value));
			}
			case BACKSPACE -> {
				nextValue =  value / 10;
			}
		}

		if(4 < countDigits(nextValue)){
			return value;
		}

		return nextValue;
	}


	@Override
	public Long part2() throws Exception {
		assert lineIterator.hasNext();

		int value = 0;
		Map<Integer, List<Button>> results = new HashMap<>();
		results.put(value, List.of()); // no buttons pressed;

		boolean changed = true;
		List<Button> buttons = parseButtons(lineIterator.next());
		while(changed){
			Map<Integer, List<Button>> changes = evaluateNextButtonPress(value, buttons, results);
			changed = !changes.isEmpty();
			if(changed) {
				results.putAll(changes);
			}
		}

		return (long) results.keySet().stream().mapToInt(v -> v).sum();
	}

	private int countDigits(int modValue) {
		int len = 0;
		while(0 < modValue){
			len++;
			modValue /= 10;
		}

		return len;
	}

	public enum Operation{
		ADD(""),
		MULTIPLY("*"),
		DIVIDE("/"),
		REPLACE("->"),
		OCTAL("oct"),
		BACKSPACE("bksp");

		final String mnemonic;

		Operation(String mnemonic) {
			this.mnemonic = mnemonic;
		}
	}

	public static class Button{
		Operation op;
		int a;
		int b;

		public Button(
				Operation op,
				int a,
				int b
		) {
			this.op = op;
			this.a = a;
			this.b = b;
		}

		@Override
		public String toString() {
			StringBuilder sb = new StringBuilder("[");
			switch (op){
				case ADD -> sb.append(a);
				case MULTIPLY -> sb.append("*").append(a);
				case DIVIDE -> sb.append("/").append(a);
				case REPLACE -> sb.append(a).append("->").append(b);
				case OCTAL -> sb.append("oct");
				case BACKSPACE -> sb.append("bksp");
			}
			return sb.append("]").toString();
		}
	}
}

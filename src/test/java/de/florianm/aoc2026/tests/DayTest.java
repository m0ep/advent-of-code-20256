package de.florianm.aoc2026.tests;

import org.junit.jupiter.api.Assertions;

import java.io.InputStream;

public class DayTest {

	public InputStream openFile(String name){
		InputStream input = getClass().getClassLoader().getResourceAsStream(name);
		Assertions.assertNotNull(input);
		return input;
	}


}

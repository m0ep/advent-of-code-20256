package de.florianm.aoc2026.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import static org.junit.jupiter.api.Assertions.*;

class LineIteratorTest {

	@Test
	void readEmpty() {
		ByteArrayInputStream bais = new ByteArrayInputStream(new byte[0]);
		LineIterator uut = new LineIterator(bais);

		assertFalse(uut.hasNext());
		assertThrows(IllegalStateException.class, uut::next);
	}

	@Test
	void readSingleLine() {
		ByteArrayInputStream bais = new ByteArrayInputStream("test".getBytes());
		LineIterator uut = new LineIterator(bais);

		assertTrue(uut.hasNext());
		assertEquals("test", uut.next());
		assertFalse(uut.hasNext());
	}

	@Test
	void readMultipleLines() {
		ByteArrayInputStream bais = new ByteArrayInputStream("line1\nline2\nline3\nline4".getBytes());
		LineIterator uut = new LineIterator(bais);

		assertTrue(uut.hasNext());
		assertEquals("line1", uut.next());
		assertEquals("line2", uut.next());
		assertEquals("line3", uut.next());
		assertEquals("line4", uut.next());
		assertFalse(uut.hasNext());
	}
}
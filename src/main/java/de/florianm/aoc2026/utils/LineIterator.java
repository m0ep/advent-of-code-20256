package de.florianm.aoc2026.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;

public class LineIterator implements Iterator<String>{
	private final BufferedReader reader;
	private boolean closed = false;

	private String nextLine;

	public LineIterator(InputStream stream) {
		this.reader = new BufferedReader(new InputStreamReader(stream));
	}

	private String readNext(){
		if(closed){
			return null;
		}

		try {
			nextLine = reader.readLine();
			return nextLine;
		} catch (IOException e){
			throw new IllegalStateException("I/O error during read", e);
		}
	}

	@Override
	public boolean hasNext(){
		boolean hasNext = null != nextLine || null != readNext();
		if(!hasNext){
			try {
				reader.close();
				closed = true;
			} catch (IOException e) {
				throw new IllegalStateException("I/O error during close");
			}
		}

		return hasNext;
	}

	@Override
	public String next() {
		if(!hasNext()){
			throw new IllegalStateException("Can't call next on finished stream");
		}

		String result = nextLine;
		nextLine = null;
		return result;
	}
}

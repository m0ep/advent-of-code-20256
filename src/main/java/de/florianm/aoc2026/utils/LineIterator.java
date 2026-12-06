package de.florianm.aoc2026.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;

public class LineIterator implements Iterator<String>{
	private final BufferedReader reader;

	private Reference<String> next;
	private boolean done = false;

	public LineIterator(InputStream stream) {
		this.reader = new BufferedReader(new InputStreamReader(stream));
	}

	private void readNext(){
		if(done){
			return;
		}

		try {
			String value  = reader.readLine();
			this.next = new WeakReference<>(value);
			done = null == value;
		} catch (IOException e){
			next = new WeakReference<>(null);
			done = true;
		}
	}

	@Override
	public boolean hasNext(){
		if(null == next){
			readNext();
		}

		return !done;
	}

	@Override
	public String next() {
		if(done){
			throw new IllegalStateException();
		} else if(null == next){
			readNext();
		}

		String result = null == next ? null : next.get();
		readNext();
		return result;
	}
}

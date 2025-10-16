package com.fdmgroup.muttableAndImmutableExercises.mutable;

import java.util.ArrayList;
import java.util.List;

public class Trainer {
	private String name;
	private List<String> streamsTaught = new ArrayList<>();
	
	public Trainer(String name) {
		this.setName(name);
	}

	public String getName() {
		return name;
	}

	@Override
	public String toString() {
		return "Trainer [name=" + name + ", streamsTaught=" + streamsTaught + "]";
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public void addStream(String stream) {
		streamsTaught.add(stream);
	}
	
	public List<String> getAllStreams(){
		return streamsTaught;
	}
	
}

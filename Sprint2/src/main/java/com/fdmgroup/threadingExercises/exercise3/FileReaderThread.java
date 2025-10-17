package com.fdmgroup.threadingExercises.exercise3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderThread extends Thread {
	private AverageCalculator averageCalculator;
	private String fileName;
	private static int count = 0;
	
	public FileReaderThread(AverageCalculator averageCalculator, String fileName) {
		this.averageCalculator = averageCalculator;
		this.fileName = fileName;
	}
	
	@Override
	public void run() {
		Thread.currentThread().setName("fileReaderThread"+count++);
		
		System.out.println(Thread.currentThread().getName()+" is running");

		
		try(BufferedReader reader = new BufferedReader(new FileReader(fileName))){
			String line;
			while((line = reader.readLine()) != null) {
				String[] array = line.split(",");
				
				for(String s: array)
					averageCalculator.addToTotal((Integer.parseInt(s)));
			}
			
			
		}catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
		}
		
		System.out.println(Thread.currentThread().getName()+" is finished");

		
	}
}

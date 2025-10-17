package com.fdmgroup.threadingExercises.exercise3;

public class AverageCalculator {
	private long total;
	private long count;
	
	public long getTotal() {
		return total;
	}
	
	public long getCount() {
		return count;
	}
	
	public void addToTotal(int number) {
		total +=number;
		count++;
	}
	
	public double calculateAverage() {
		return total/count;
	}
}

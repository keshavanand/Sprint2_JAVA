package com.fdmgroup.designpatternexercises;

public class Utility {
	
	private static Utility utilityInstance;
	
	private Utility() {
	}
	
	public synchronized static Utility getUtilityInstance() {
		if (utilityInstance == null) {
            utilityInstance = new Utility();
        }
        return utilityInstance;
    }
	
	public double maximumNumber(double a, double b) {
		return Math.max(a, b);
	}
	
	public double minimumNumber(double a, double b) {
		return Math.min(a, b);
	}
	
	public double sqaureRoot(double a) {
		return Math.sqrt(a);
	}
}

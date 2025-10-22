package com.fdmgroup.designpatternexercises.builderpattern;

public class NutritionFacts {
	private final int servingSize;
	private final int servings;
	private final int calories;
	private final int protien;
	private final int carbs;
	private final int sodium;
	
	public static class Builder{
		private final int servingSize;
		private final int servings;
		
		private int calories=0;
		private int protien=0;
		private int carbs=0;
		private int sodium=0;
		
		public Builder(int servingSize, int servings) {
			this.servingSize = servingSize;
			this.servings = servings;
		}
		
		public Builder withCalories(int calories) {
			this.calories = calories;
			return this;
		}
		public Builder withProtien(int protien) {
			this.protien = protien;
			return this;
		}public Builder withCarbs(int carbs) {
			this.carbs = carbs;
			return this;
		}public Builder withSodium(int sodium) {
			this.sodium = sodium;
			return this;
		}
		public NutritionFacts build() {
			return new NutritionFacts(this);
		}
		
	}
	
	private NutritionFacts(Builder builder) {
		this.servingSize = builder.servingSize;
		this.servings = builder.servings;
		this.calories = builder.calories;
		this.protien = builder.protien;
		this.carbs = builder.carbs;
		this.sodium = builder.sodium;
		
	}

	@Override
	public String toString() {
		return "NutritionFacts [servingSize=" + servingSize + ", servings=" + servings + ", calories=" + calories
				+ ", protien=" + protien + ", carbs=" + carbs + ", sodium=" + sodium + "]";
	}	
}

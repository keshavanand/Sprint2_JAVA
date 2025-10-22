package com.fdmgroup.designpatternexercises.builderpattern;

public class Runner {
	public static void main(String[] args) {
		NutritionFacts nutritionFacts = new NutritionFacts.Builder(5, 2)
										.withCalories(100).withProtien(24)
										.build();
		
		System.out.println(nutritionFacts);
		
		MessageBuilder message = MessageBuilder.getBuilder()
								.setContent("hi").setDelivered(false)
								.build();
		
		System.out.println(message);
	}
}

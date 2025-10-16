package com.fdmgroup.muttableAndImmutableExercises.immutable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.fdmgroup.muttableAndImmutableExercises.mutable.Trainee;
import com.fdmgroup.muttableAndImmutableExercises.mutable.Trainer;

public class Runner {
	public static void main(String[] args) {
		Trainee trainee1 = new Trainee("Keshav","Science",1);
		Trainee trainee2 = new Trainee("Kamal","Math",2);
		Trainee trainee3 = new Trainee("Simran","Arts",3);

		List<Trainee> trainees = new ArrayList<>(Arrays.asList(trainee1,trainee2,trainee3));
		
		Trainer trainer = new Trainer("Teacher");
		trainer.addStream("Science");
		trainer.addStream("Math");
		trainer.addStream("Arts");
		
		CompletedClass completedClass = new CompletedClass("Sprint1",trainer, trainees);
		
		trainee1.setWeek(5);
		trainee2.setWeek(5);
		trainee3.setWeek(5);
		
		List<Trainee> trainees2 = completedClass.getTRAINEES();
		
		for(Trainee trainee: trainees2) {
			System.out.println(trainee);
		}
		
		trainer.addStream("Software");
		
		System.out.println(completedClass.getTRAINER().getAllStreams());
	}
}

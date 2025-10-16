package com.fdmgroup.muttableAndImmutableExercises.immutable;

import java.util.ArrayList;
import java.util.List;

import com.fdmgroup.muttableAndImmutableExercises.mutable.Trainee;
import com.fdmgroup.muttableAndImmutableExercises.mutable.Trainer;

public class CompletedClass {
	private final String SUBJECT;
	private final Trainer TRAINER;
	private final List<Trainee> TRAINEES = new ArrayList<>();
	
	public CompletedClass(String subject, Trainer trainer, List<Trainee> trainees){
		this.SUBJECT = subject;
		this.TRAINER = new Trainer(trainer.getName());
		
		for(String stream: trainer.getAllStreams()) {
			this.TRAINER.addStream(stream);
		}
		
		for(Trainee trainee: trainees) {
			Trainee clonedTrainee = new Trainee(trainee.getName(),trainee.getStream(), trainee.getWeek());
			TRAINEES.add(clonedTrainee);
		}
	}

	public String getSUBJECT() {
		return SUBJECT;
	}

	public Trainer getTRAINER() {
		Trainer trainer = new Trainer(TRAINER.getName());
		for(String stream: TRAINER.getAllStreams()) {
			trainer.addStream(stream);
		}
		return trainer;
		
		
	}

	@Override
	public String toString() {
		return "CompletedClass [SUBJECT=" + SUBJECT + ", TRAINER=" + TRAINER + ", TRAINEES=" + TRAINEES + "]";
	}

	public List<Trainee> getTRAINEES() {
		List<Trainee> trainees = new ArrayList<>();
		
		for(Trainee trainee: TRAINEES) {
			Trainee clonedTrainee = new Trainee(trainee.getName(),trainee.getStream(), trainee.getWeek());
			trainees.add(clonedTrainee);
		}
		return trainees;
	}
	
}

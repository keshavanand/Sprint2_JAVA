package com.fdmgroup.userstory3;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SafetyDepositBoxService {
	private static SafetyDepositBoxService safetDepositBoxService;
	private List<SafetyDepositBox> safetyDepositBoxes;
	private static int numberOfSafetyDepositBox;
	public static int threadWaitCounter;//flag used to count how many times threads was kept waiting
	
	private SafetyDepositBoxService(){
		safetyDepositBoxes = new ArrayList<>();
	}
	
	public static int getNumberOfSafetyDepositBox() {
		return numberOfSafetyDepositBox;
	}
	public synchronized static void setNumberOfSafetyDepositBox(int numberOfSafetyDepositBox) {
		SafetyDepositBoxService.numberOfSafetyDepositBox = numberOfSafetyDepositBox;
	}

	public synchronized static SafetyDepositBoxService getInstance() {
		if(safetDepositBoxService == null)
			safetDepositBoxService = new SafetyDepositBoxService();
		return safetDepositBoxService;
	}
	public List<SafetyDepositBox> getSafetyDepositBoxes(){
		return safetyDepositBoxes;
	}
	
	public synchronized SafetyDepositBox allocateSafetyDepositBox() {
		
		SafetyDepositBox safetyDepositBox = null;
		Optional<SafetyDepositBox> safetyDepositBoxOptional = safetDepositBoxService.getReleasedSafetyDepositBox();
		
		while(!safetyDepositBoxOptional.isPresent() && safetyDepositBoxes.size()>=numberOfSafetyDepositBox) {
			try {
				System.out.println(Thread.currentThread().getName()+" No box available and limit of "+numberOfSafetyDepositBox+" boxes is reached,"
						+ "waiting for a box to be available");
				threadWaitCounter++;
				wait();
				safetyDepositBoxOptional = safetDepositBoxService.getReleasedSafetyDepositBox();
			} catch (InterruptedException e) {
				e.printStackTrace();
			    Thread.currentThread().interrupt();
			}
		}
		
		if(safetyDepositBoxOptional.isPresent()) {
			safetyDepositBoxOptional.get().setAlloted(true);
			safetyDepositBox =  safetyDepositBoxOptional.get();
			
		}else if(safetyDepositBoxes.size()<numberOfSafetyDepositBox) {
			SafetyDepositBox newSafetyDepositBox = new SmallSafetyDepositBox();
			safetyDepositBoxes.add(newSafetyDepositBox);
			newSafetyDepositBox.setAlloted(true);
			safetyDepositBox = newSafetyDepositBox;
		}
		return safetyDepositBox;
	}
	
	public synchronized Optional<SafetyDepositBox> getReleasedSafetyDepositBox(){
		return safetyDepositBoxes.stream().filter(b->!b.isAlloted()).findFirst();
	}
	
	public synchronized void releaseSafetyDepsoitBox(SafetyDepositBox safetyDepositBox) {
		safetyDepositBox.setAlloted(false);
		notifyAll();
	}
	
	public int getNumberOfAvailableSafetyDepositBoxes() {
		return (int)(safetyDepositBoxes.stream().filter(b->!b.isAlloted()).count());
	}
}

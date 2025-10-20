package com.fdmgroup.userstory3;

public class Test2 {

	public static void main(String[] args) {
		SafetyDepositBoxService safetyDepositBoxService = SafetyDepositBoxService.getInstance();
		SafetyDepositBoxService.setNumberOfSafetyDepositBox(2);

		Thread thread1 = new Thread(()->{
			SafetyDepositBox safetyDepositBox1 = safetyDepositBoxService.allocateSafetyDepositBox();
			
			try {
				System.out.println("Got a box waitng 5 sec");
				Thread.sleep(5000);
				safetyDepositBoxService.releaseSafetyDepsoitBox(safetyDepositBox1);
			} catch (InterruptedException e) {
				e.printStackTrace();
				Thread.currentThread().interrupt();
			}
		});
		
		Thread thread2 = new Thread(()->{
			SafetyDepositBox safetyDepositBox2 = safetyDepositBoxService.allocateSafetyDepositBox();
			
			try {
				System.out.println("Got a box waitng 5 sec");
				Thread.sleep(5000);
				safetyDepositBoxService.releaseSafetyDepsoitBox(safetyDepositBox2);
			} catch (InterruptedException e) {
				e.printStackTrace();
			    Thread.currentThread().interrupt();
			}
		});
		
		Thread thread3 = new Thread(()->{
			SafetyDepositBox safetyDepositBox2 = safetyDepositBoxService.allocateSafetyDepositBox();
			
			try {
				System.out.println("Got a box waitng 5 sec");
				Thread.sleep(5000);
				safetyDepositBoxService.releaseSafetyDepsoitBox(safetyDepositBox2);
			} catch (InterruptedException e) {
				e.printStackTrace();
			    Thread.currentThread().interrupt();
			}
		});
		
		thread1.start();
		thread2.start();
		thread3.start();
		
		try {
			thread1.join();
			thread2.join();
			thread3.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		    Thread.currentThread().interrupt();
		}
		
		System.out.println("Main thread finished");
		
	}

}

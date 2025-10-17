package com.fdmgroup.threadingExercises.exercise3;

public class Runner {

	public static void main(String[] args) {
//		System.out.println(Thread.currentThread().getName()+" is running");
//
//		AverageCalculator averageCalculator = new AverageCalculator();
//		
//		String filename = "C:\\temp\\testRecords.txt";
//		
//		FileReaderThread fileReaderThread = new FileReaderThread(averageCalculator,filename);
//
//		fileReaderThread.start();
//		
//		try {
//			fileReaderThread.join();
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//		
//		System.out.println("Total: "+averageCalculator.getTotal()+" Count: "+averageCalculator.getCount()+
//							" Average: "+averageCalculator.calculateAverage());
//		
//		System.out.println(Thread.currentThread().getName()+" is finished");
		
		
		System.out.println("Application is started");
		
		AverageCalculator averageCalculator = new AverageCalculator();
		
		Thread currentTotalThread = new Thread(()->{
			while(true) {
				System.out.println("Current Total: "+averageCalculator.getTotal()+
						" Count: "+averageCalculator.getCount());
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					e.printStackTrace();
					break;
				}
			}
		});
		
		
		String filename1 = "C:\\temp\\records1.txt";
		String filename2 = "C:\\temp\\records2.txt";
		
		FileReaderThread fileReaderThread1 = new FileReaderThread(averageCalculator,filename1);
		FileReaderThread fileReaderThread2 = new FileReaderThread(averageCalculator,filename2);
		
		fileReaderThread1.start();
		fileReaderThread2.start();
		currentTotalThread.start();
		
		try {
			fileReaderThread1.join();
			fileReaderThread2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("Total: "+averageCalculator.getTotal()+" Count: "+averageCalculator.getCount()+
				" Average: "+averageCalculator.calculateAverage());
		
		currentTotalThread.interrupt();
		
	}

}

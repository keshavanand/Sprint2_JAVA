package com.fdmgroup.threadingExercises;

public class ThreadManagerChild extends ThreadManager {

	public void createThreads(int number) {
		for (int i =0; i<number;i++) {
			Thread thread = new Thread(()->{
				System.out.println(Thread.currentThread().getName()+" child is running");
			});
			thread.setName("thread"+i);
			
			threads.add(thread);
		}
	}
}

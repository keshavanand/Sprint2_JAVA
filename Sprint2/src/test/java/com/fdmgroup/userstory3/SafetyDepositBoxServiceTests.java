package com.fdmgroup.userstory3;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SafetyDepositBoxServiceTests {
	SafetyDepositBoxService safetyDepositBoxService;
	
	@BeforeEach
	void setUp() throws Exception {
		SafetyDepositBoxService.setNumberOfSafetyDepositBox(2);
		safetyDepositBoxService = SafetyDepositBoxService.getInstance();
		safetyDepositBoxService.threadWaitCounter = 0;//countlatch
	}

	@Test
	void when_twoThreads_tryToaquireBox_NoThreadWasWaited_AndThreadWaitCounterReturn0() {
		
		int expectedWait = 0;
		
		Thread thread1 = new Thread(()->{
			SafetyDepositBox safetyDepositBox1 = safetyDepositBoxService.allocateSafetyDepositBox();
			
			try {
				System.out.println(Thread.currentThread().getName() + " acquired safety box waiting 5 sec to release it");				
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
				Thread.currentThread().interrupt();
			}finally {
				safetyDepositBoxService.releaseSafetyDepsoitBox(safetyDepositBox1);
			}
		},"Thread-1");
		
		Thread thread2 = new Thread(()->{
			SafetyDepositBox safetyDepositBox2 = safetyDepositBoxService.allocateSafetyDepositBox();
			
			try {
				System.out.println(Thread.currentThread().getName() + " acquired safety box waiting 5 sec to release it");				
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			    Thread.currentThread().interrupt();
			}finally {
				safetyDepositBoxService.releaseSafetyDepsoitBox(safetyDepositBox2);
			}
		},"Thread-2");
		
		thread1.start();
		thread2.start();
		
		try {
			thread1.join();
			thread2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		    Thread.currentThread().interrupt();
		}
		
		assertEquals(expectedWait,SafetyDepositBoxService.threadWaitCounter);
	}
	
	@Test
	void when_threeThreads_tryToaquireBox_OneThreadWasWaited_AndThreadWaitCounterReturn1() {
		
		int expectedWait = 1;
		
		Thread thread1 = new Thread(()->{
			SafetyDepositBox safetyDepositBox1 = safetyDepositBoxService.allocateSafetyDepositBox();
			
			try {
				System.out.println(Thread.currentThread().getName() + " acquired safety box waiting 5 sec to release it");				
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
				Thread.currentThread().interrupt();
			}finally {
				safetyDepositBoxService.releaseSafetyDepsoitBox(safetyDepositBox1);
			}
		},"Thread-1");
		
		Thread thread2 = new Thread(()->{
			SafetyDepositBox safetyDepositBox2 = safetyDepositBoxService.allocateSafetyDepositBox();
			
			try {
				System.out.println(Thread.currentThread().getName() + " acquired safety box waiting 5 sec to release it");				
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			    Thread.currentThread().interrupt();
			}finally {
				safetyDepositBoxService.releaseSafetyDepsoitBox(safetyDepositBox2);
			}
		},"Thread-2");
		
		Thread thread3 = new Thread(()->{
			SafetyDepositBox safetyDepositBox2 = safetyDepositBoxService.allocateSafetyDepositBox();
			
			try {
				System.out.println(Thread.currentThread().getName() + " acquired safety box waiting 5 sec to release it");				
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			    Thread.currentThread().interrupt();
			}finally {
				safetyDepositBoxService.releaseSafetyDepsoitBox(safetyDepositBox2);
			}
		},"Thread-3");
		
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
		
		assertEquals(expectedWait,SafetyDepositBoxService.threadWaitCounter);
	}

}

package com.fdmgroup.Story1FeesTests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fdmgroup.Story1Fees.FeeCalculatorService;
import com.fdmgroup.Story1Fees.FeeCalculatorServiceImpl;

class FeeCalculatorServiceTest {
	private FeeCalculatorService feeCalculatorService;
	
	@BeforeEach
	void setUp() {
		feeCalculatorService = new FeeCalculatorServiceImpl();
	}

	@Test
	void whenBalanceLessThan100_isPassedToCalculateFeeMethodOfCalculatorService_theMethodReturns20() {
		double expectedFees = 20;
		
		double actualFees = feeCalculatorService.calculateFee(60.0);
		
		assertEquals(expectedFees,actualFees);
	}
	
	@Test
	void whenBalance100_isPassedToCalculateFeeMethodOfCalculatorService_theMethodReturns20() {
		double expectedFees = 20;
		
		double actualFees = feeCalculatorService.calculateFee(100);
		
		assertEquals(expectedFees,actualFees);
	}
	@Test
	void whenBalanceGreatorThan100AndLessThan500_isPassedToCalculateFeeMethodOfCalculatorService_theMethodReturns15() {
		double expectedFees = 15;
		
		double actualFees = feeCalculatorService.calculateFee(250.0);
		
		assertEquals(expectedFees,actualFees);
	}
	@Test
	void whenBalance500_isPassedToCalculateFeeMethodOfCalculatorService_theMethodReturns15() {
		double expectedFees = 15;
		
		double actualFees = feeCalculatorService.calculateFee(500);
		
		assertEquals(expectedFees,actualFees);
	}
	@Test
	void whenBalanceGreatorThan500AndLessThan1000_isPassedToCalculateFeeMethodOfCalculatorService_theMethodReturns10() {
		double expectedFees = 10;
		
		double actualFees = feeCalculatorService.calculateFee(800);
		
		assertEquals(expectedFees,actualFees);
	}
	@Test
	void whenBalance1000_isPassedToCalculateFeeMethodOfCalculatorService_theMethodReturns10() {
		double expectedFees = 10;
		
		double actualFees = feeCalculatorService.calculateFee(1000);
		
		assertEquals(expectedFees,actualFees);
	}
	@Test
	void whenBalanceGreatorThan1000AndLessThan2000_isPassedToCalculateFeeMethodOfCalculatorService_theMethodReturns5() {
		double expectedFees = 5;
		
		double actualFees = feeCalculatorService.calculateFee(1600.0);
		
		assertEquals(expectedFees,actualFees);
	}
	@Test
	void whenBalance2000_isPassedToCalculateFeeMethodOfCalculatorService_theMethodReturns5() {
		double expectedFees = 5;
		
		double actualFees = feeCalculatorService.calculateFee(2000);
		
		assertEquals(expectedFees,actualFees);
	}
	@Test
	void whenBalanceGreatorThan2000_isPassedToCalculateFeeMethodOfCalculatorService_theMethodReturns0() {
		double expectedFees = 0;
		
		double actualFees = feeCalculatorService.calculateFee(3000);
		
		assertEquals(expectedFees,actualFees);
	}

}

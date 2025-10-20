package com.fdmgroup.streamsExercises;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

import com.fdmgroup.lambdaExercises.BankAccount;

public class Runner {

	public static void main(String[] args) {

		BankAccount account1 = new BankAccount(12345678, 987654, "Mr J Smith", "savings", 1.1, 25362.91);
		BankAccount account2 = new BankAccount(87654321, 234567, "Ms J Jones", "current/checking", 0.2, 550.00);
		BankAccount account3 = new BankAccount(74639572, 946284, "Dr T Williams", "savings", 1.1, 4763.32);
		BankAccount account4 = new BankAccount(94715453, 987654, "Ms S Taylor", "savings", 1.1, 10598.01);
		BankAccount account5 = new BankAccount(16254385, 234567, "Mr P Brown", "current/checking", 0.2, -195.74);
		BankAccount account6 = new BankAccount(38776543, 946284, "Ms F Davies", "current/checking", 0.2, -503.47);
		BankAccount account7 = new BankAccount(87609802, 987654, "Mr B Wilson", "savings", 1.1, 2.50);
		BankAccount account8 = new BankAccount(56483769, 234567, "Dr E Evans", "current/checking", 0.2, -947.72);
		
		List<BankAccount> accounts =new ArrayList<>(Arrays.asList(account1, account2,account3,account4,
				account5,account6,account7,account8));
		//1.2 Use streams to find the following information
		long totalCurrentAccounts = accounts.stream().filter(a->a.getAccountType()=="current/checking").count();
		System.out.println("No of Current accounts: "+totalCurrentAccounts);
		
		long numberOfAccountsOverdrawn = accounts.stream().filter(a->a.getBalance()<0).count();
		System.out.println("No of accounts overdrawn: "+numberOfAccountsOverdrawn);
		
		OptionalDouble highestAccountBalance = accounts.stream().mapToDouble(a->a.getBalance()).max();
		System.out.println("Highest Account Balance: "+highestAccountBalance.orElse(0.0));

		OptionalDouble averageBalance = accounts.stream().mapToDouble(a->a.getBalance()).average();
		System.out.println("Average Balance: "+averageBalance.orElse(0.0));
		
		OptionalDouble averageBalanceOfCreditAccounts = accounts.stream().filter(a->a.getBalance()>0)
														.mapToDouble(a->a.getBalance()).average();
		System.out.println("Average Balance of accounts in credit: "+averageBalanceOfCreditAccounts.orElse(0.0));
		
		double sumOfOverdrafts = accounts.stream().filter(a->a.getBalance()<0)
				.mapToDouble(a->a.getBalance()).sum();
		System.out.println("Sum Of overdrawns: "+sumOfOverdrafts);
		
		double totalInterestOnAccountsToBePaidInCredit = accounts.stream().filter(a->a.getBalance()>0)
				.mapToDouble(a->a.getBalance()*a.getInterestRate()/100).sum();
		System.out.println("Sum of Total Interest to paid by account in credit: "+totalInterestOnAccountsToBePaidInCredit);

		
		//1.3 Use streams to do the following operations
		ArrayList<String> namesOfOverdrawn = accounts.stream().filter(a->a.getBalance()<0).map(a->a.getAccountHolder())
											.collect(Collectors.toCollection(()->new ArrayList<String>()));
		System.out.println("Names of Account overdrawn: "+ namesOfOverdrawn);
		
		accounts.stream().filter(a->"savings".equals(a.getAccountType())).forEach(a->a.setInterestRate(a.getInterestRate()+1.3));
		System.out.println(accounts);
		
		accounts.stream().filter(a->a.getBankCode()==234567).forEach(a->a.setBankCode(123456));
		System.out.println(accounts);
		
		ArrayList<BankAccount> newAccounts = accounts.stream().filter(a->a.getBankCode()==987654)
											.collect(Collectors.toCollection(()->new ArrayList<>()));
		System.out.println(newAccounts);
		
	    newAccounts = accounts.stream().filter(a->a.getAccountHolder().startsWith("Dr"))
				.collect(Collectors.toCollection(()->new ArrayList<>()));
		System.out.println(newAccounts);
		
		//1.4 Use the streams reduce() method to find the following
		System.out.println("1.4 Use the streams reduce() method to find the following");
		
		Optional<BankAccount> highestBalanceAccount = accounts.stream().reduce((a,b)->(a.getBalance()>b.getBalance())?a:b);
		highestBalanceAccount.ifPresent((value)->System.out.println(value));
		
		Optional<BankAccount> lowestBalance = accounts.stream().filter(a->a.getBankCode()==987654)
											.reduce((a,b)->(a.getBalance()<b.getBalance()?a:b));
		lowestBalance.ifPresent((value)->System.out.println(value));

	}

}

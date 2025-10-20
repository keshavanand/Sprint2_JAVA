package com.fdmgroup.lambdaExercises;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;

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
		
		//1.2 Writing lambdas to implement functional interaces
		Function<BankAccount,String> getCustomerNameAndBalance = 
				bankAccount -> "Name: "+bankAccount.getAccountHolder() +" Balance: " +bankAccount.getBalance();
				
	    System.out.println(getCustomerNameAndBalance.apply(account3));
	    System.out.println(getCustomerNameAndBalance.apply(account4));
	    
	    
	    ToDoubleFunction<BankAccount> getInterestDue =
	    		bankAccount -> ((bankAccount.getBalance() * bankAccount.getInterestRate()) / 100);
	    		
	    System.out.println("Interest due: "+getInterestDue.applyAsDouble(account2));
	    
	    ToDoubleFunction<BankAccount> getInterestDueWithOverdrawn =
	    		bankAccount -> bankAccount.getBalance() < 0 ? 0.0 : ((bankAccount.getBalance() * bankAccount.getInterestRate()) / 100);
	    		
	    System.out.println("Interest due: "+getInterestDueWithOverdrawn.applyAsDouble(account2));
	    System.out.println("Interest due: "+getInterestDueWithOverdrawn.applyAsDouble(account8));
	    
	    Predicate<BankAccount> isCurrentAccount =
	    		bankAccount -> bankAccount.getAccountType() == "current/checking";
	    		
	    System.out.println("Account type is current: "+isCurrentAccount.test(account1));
	    System.out.println("Account type is current: "+isCurrentAccount.test(account6));
	    
	    Predicate<BankAccount> isOverdrawn =
	    		bankAccount -> bankAccount.getBalance() < 0 ;
	    		
	    System.out.println("Account is Overdrawn:"+isOverdrawn.test(account5));
	    System.out.println("Account is Overdrawn:"+isOverdrawn.test(account7));
	    
	    BinaryOperator<BankAccount> getHighestBalance =
	    		(accountA, accountB) -> accountA.getBalance() > accountB.getBalance() ? accountA : accountB;
	    		
	    System.out.println(getHighestBalance.apply(account3,account4));

	 
	    Consumer<BankAccount> deductFee = account -> account.setBalance(account.getBalance() - 10);
	    deductFee.accept(account2);
	    deductFee.accept(account6);
	    
	    System.out.println("Balance after fee: "+ account2.getBalance());
	    System.out.println("Balance after fee: "+ account6.getBalance());
	    
	    BiConsumer<BankAccount, Integer> deductValue = 
	    		(account, value) -> account.setBalance(account.getBalance() - value);
	    		
	    deductValue.accept(account1, 100);
	    deductValue.accept(account5, 50);
	    
	    System.out.println("Balance after fee: "+ account1.getBalance());
	    System.out.println("Balance after fee: "+ account5.getBalance());
	    
	    //1.3 Writing lambdas for List methods
	    List<BankAccount> accounts =new ArrayList<>(Arrays.asList(account1, account2,account3,account4,
	    										account5,account6,account7,account8));
	    accounts.forEach(account->System.out.println(account));
	    
	    accounts.forEach(deductFee);
	    accounts.removeIf(account->account.getBalance()<=-500);
	    
	    accounts.removeIf(a->a.getAccountType()=="savings");
	    
	    System.out.println("--------------------------Final Print----------------------");
	    accounts.forEach(account->System.out.println(account));
	    
	    //1.4 Writing lambdas for Comparators
	    System.out.println("-------------1.4 Writing lambdas for Comparators----------------");
	    List<BankAccount> accounts1 =new ArrayList<>(Arrays.asList(account1, account2,account3,account4,
				account5,account6,account7,account8));
	    
	    Consumer<BankAccount> printAccount = a->System.out.println(a);
	    
	    Comparator<BankAccount> sortByBalance =
	    		(a1,a2) -> (int)(a1.getBalance() - a2.getBalance());
	    		
	    System.out.println("Sort by balance");
	    accounts1.sort(sortByBalance);
	    accounts1.forEach(printAccount);
	    
	    System.out.println("Sort by accountType");
	    Comparator<BankAccount> sortByAccountType =
	    		(a1,a2) -> a1.getAccountType().compareTo(a2.getAccountType());
	    accounts1.sort(sortByAccountType);
	    accounts1.forEach(printAccount);

	    System.out.println("Sort by accountNumer");
	    Comparator<BankAccount> sortByAccountNumber =
	    		(a1,a2) -> a1.getAccountNumber() - a2.getAccountNumber();
	    accounts1.sort(sortByAccountNumber);
	    accounts1.forEach(printAccount);

	    System.out.println("Sort by accountType than by balance");
	    Comparator<BankAccount> sortByAccountTypeAndBalance =
	    		sortByAccountType.thenComparing(sortByBalance);
	    accounts1.sort(sortByAccountTypeAndBalance);
	    accounts1.forEach(printAccount);
	    
	    //1.5 Writing lambdas for Map.merge
	    System.out.println("1.5 Writing lambdas for Map.merge");
	    
	    Map<Integer, Integer> map = new HashMap<>();
	    
	    BinaryOperator<Integer> countBankAccounts =
	    		(value1,value2) -> value1+value2;
	    		
	    for(BankAccount bankAccount: accounts1) {
	    	map.merge(bankAccount.getBankCode(), 1,countBankAccounts);
	    }
	    
	    map.forEach((k,v)->System.out.println("Account code: "+k+" has: "+v+" account."));
	    
	    Map<Integer, Double> map1 = new HashMap<>();
	    
	    BinaryOperator<Double> countBankBalances =
	    		(value1,value2) -> value1+value2;
	    		
	    for(BankAccount bankAccount: accounts1) {
	    	map1.merge(bankAccount.getBankCode(), bankAccount.getBalance(),countBankBalances);
	    }
	    
	    map1.forEach((k,v)->System.out.println("Account code: "+k+" has: "+v+" Accumlative total Balance."));
	}

}

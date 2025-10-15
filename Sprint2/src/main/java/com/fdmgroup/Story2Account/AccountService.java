package com.fdmgroup.Story2Account;

import java.util.List;

public interface AccountService {
	List<Account> getAccounts();
	Account createAccount(Account account);
	void removeAccount(Account account);
}

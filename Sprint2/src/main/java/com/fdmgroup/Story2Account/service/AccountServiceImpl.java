package com.fdmgroup.Story2Account.service;

import java.util.List;

import com.fdmgroup.Story2Account.Account;
import com.fdmgroup.Story2Account.AccountReaderDao;
import com.fdmgroup.Story2Account.AccountService;
import com.fdmgroup.Story2Account.AccountWriterDao;

public class AccountServiceImpl implements AccountService{
	private AccountReaderDao accountReaderDao;
	private AccountWriterDao accountWriterDao;

	public AccountServiceImpl(AccountReaderDao accountReaderDao, AccountWriterDao accountWriterDao) {
		this.setAccountReaderDao(accountReaderDao);
		this.setAccountWriterDao(accountWriterDao);
	}

	public AccountReaderDao getAccountReaderDao() {
		return accountReaderDao;
	}

	public void setAccountReaderDao(AccountReaderDao accountReaderDao) {
		this.accountReaderDao = accountReaderDao;
	}

	public AccountWriterDao getAccountWriterDao() {
		return accountWriterDao;
	}

	public void setAccountWriterDao(AccountWriterDao accountWriterDao) {
		this.accountWriterDao = accountWriterDao;
	}
	
	@Override
	public List<Account> getAccounts() {
		return accountReaderDao.readAccounts();
	}

	@Override
	public Account createAccount(Account account) {
		return accountWriterDao.createAccount(account);
	}

	@Override
	public void removeAccount(Account account) {
		accountWriterDao.deleteAccount(account);
	}

}

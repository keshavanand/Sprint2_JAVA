package com.fdmgroup.Story2AccountTests;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fdmgroup.Story2Account.Account;
import com.fdmgroup.Story2Account.AccountReaderDao;
import com.fdmgroup.Story2Account.AccountService;
import com.fdmgroup.Story2Account.AccountWriterDao;
import com.fdmgroup.Story2Account.service.AccountServiceImpl;

class AccountServiceTests {
	private AccountService accountService;
	private AccountReaderDao mockAccountReaderDao;
	private AccountWriterDao mockAccountWriterDao;
	private List<Account> accounts = new ArrayList<>();
	private Account mockAccount1;
	@BeforeEach
	void setUp() {
		mockAccountReaderDao = mock(AccountReaderDao.class);
		mockAccountWriterDao = mock(AccountWriterDao.class);
		
		mockAccount1 = mock(Account.class);
		Account mockAccount2 = mock(Account.class);
		
		accounts.add(mockAccount1);
		accounts.add(mockAccount2);

		accountService = new AccountServiceImpl(mockAccountReaderDao,mockAccountWriterDao);
	}

	@Test
	void getAccountsMethodOfAccountServiceImpl_returnsListOfAccount_RecievedFrom_AccountReaderDAOs_ReadAccountsMethod() {
		List<Account> expectedAccounts = accounts;
		
		when(mockAccountReaderDao.readAccounts()).thenReturn(accounts);
		
		List<Account> actualAccounts = accountService.getAccounts();
		
		assertSame(expectedAccounts,actualAccounts);
	}
	
	@Test
	void removeAccountMethodOfAccountServiceImp_calls_thedeleteAccountMethodOfAccountWriteDao_PassingSameAccount_whenCalled() {
		Account account = mock(Account.class);
		
		accountService.removeAccount(account);
		
		verify(mockAccountWriterDao,times(1)).deleteAccount(account);
	}
	
	@Test
	void createAccountMethodOfAccountServiceImp_calls_thecreateAccountMethodOfAccountWriteDao_PassingSameAccount_whenCalled() {
		
		accountService.createAccount();
		
		verify(mockAccountWriterDao,times(1)).createAccount();
	}
	@Test
	void createAccountMethodOfAccountServiceImp_getTheSameObjectReturned_whatever_theAccountWriterDaoReturns() {
		
		when(mockAccountWriterDao.createAccount()).thenReturn(mockAccount1);
		Account account = accountService.createAccount();

		assertSame(mockAccount1, account);
		
	}

}

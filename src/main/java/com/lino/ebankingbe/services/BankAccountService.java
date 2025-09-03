package com.lino.ebankingbe.services;

import com.lino.ebankingbe.dtos.*;
import com.lino.ebankingbe.exceptions.BalanceNotSufficientException;
import com.lino.ebankingbe.exceptions.BankAccountNotFoundException;
import com.lino.ebankingbe.exceptions.CustomerNotFoundException;

import java.util.List;

public interface BankAccountService
{

    List<CustomerDTO> listCustomers();
    CustomerDTO customerById(Long customerId) throws CustomerNotFoundException;
    CustomerDTO saveCustomer(CustomerDTO customerDTO);
    CustomerDTO updateCustomer(Long customerId, CustomerDTO customerDTO) throws CustomerNotFoundException;
    void deleteCustomer(Long customerId);
    List<CustomerDTO> searchCustomers(String keyword);

    CurrentAccountDTO saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException;
    SavingAccountDTO saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException;
    BankAccountDTO bankAccountById(String accountId) throws BankAccountNotFoundException;
    List<BankAccountDTO> listBankAccounts();

    List<AccountOperationDTO> listOperationsByIdAccount(String idAccount);
   // AccountOperation saveAccountOperation(AccountOperation accountOperation);

    AccountOperationDTO debit(String accountId, double amount, String description) throws BankAccountNotFoundException, BalanceNotSufficientException;
    AccountOperationDTO credit(String accountId, double amount, String description) throws BankAccountNotFoundException;
    void transfer(String fromAccountId, String toAccountId, double amount) throws BalanceNotSufficientException, BankAccountNotFoundException;

   // AccountHistoryDTO getAccountHistory(String accountId, int pageNumber, int pageSize) throws BankAccountNotFoundException;
    AccountHistoryDTO getAccountHistory(String accountId, int page, int size) throws BankAccountNotFoundException;
   }

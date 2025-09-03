package com.lino.ebankingbe.mappers;

import com.lino.ebankingbe.dtos.AccountOperationDTO;
import com.lino.ebankingbe.dtos.CurrentAccountDTO;
import com.lino.ebankingbe.dtos.CustomerDTO;
import com.lino.ebankingbe.dtos.SavingAccountDTO;
import com.lino.ebankingbe.entities.*;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
@Data
public class BankAccountMapperImpl {

    public Customer toCustomer(CustomerDTO customerDTO) {
        Customer customer = new Customer();
        // permet de transformer un objet CustomerDTO en Customer
        BeanUtils.copyProperties(customerDTO, customer);
        return customer;
    }
    public CustomerDTO toCustomerDTO(Customer customer) {
        CustomerDTO customerDTO = new CustomerDTO();
        // permet de transformer un objet Customer en CustomerDTO
        BeanUtils.copyProperties(customer, customerDTO);
        return customerDTO;
    }
    public SavingAccountDTO toSavingBankAccountDTO(SavingAccount savingAccount) {
        SavingAccountDTO savingBankAccountDTO = new SavingAccountDTO();
        BeanUtils.copyProperties(savingAccount, savingBankAccountDTO);
        savingBankAccountDTO.setCustomerDTO(toCustomerDTO(savingAccount.getCustomer()));
        savingBankAccountDTO.setAccountType(savingAccount.getClass().getSimpleName());
        return savingBankAccountDTO;
    }
    public SavingAccount toSavingBankAccount(SavingAccountDTO savingBankAccountDTO) {
        SavingAccount savingAccount = new SavingAccount();
        BeanUtils.copyProperties(savingBankAccountDTO, savingAccount);
        savingAccount.setCustomer(toCustomer(toCustomerDTO(savingAccount.getCustomer())));
        return savingAccount;
    }
    public CurrentAccountDTO toCurrentAccountDTO(CurrentAccount currentAccount) {
        CurrentAccountDTO currentAccountDTO = new CurrentAccountDTO();
        BeanUtils.copyProperties(currentAccount, currentAccountDTO);
        currentAccountDTO.setCustomerDTO(toCustomerDTO(currentAccount.getCustomer()));
       currentAccountDTO.setAccountType(currentAccount.getClass().getSimpleName());
        return currentAccountDTO;
    }
    public CurrentAccount toCurrentAccount(CurrentAccountDTO currentAccountDTO) {
        CurrentAccount currentAccount = new CurrentAccount();
        BeanUtils.copyProperties(currentAccountDTO, currentAccount);
        currentAccount.setCustomer(toCustomer(toCustomerDTO(currentAccount.getCustomer())));
        return currentAccount;
    }
    public AccountOperation toAccountOperation(AccountOperationDTO accountOperationDTO) {
        AccountOperation accountOperation = new AccountOperation();
        BeanUtils.copyProperties(accountOperationDTO, accountOperation);
        return accountOperation;
    }
    public AccountOperationDTO toAccountOperationDTO(AccountOperation accountOperation) {
        AccountOperationDTO accountOperationDTO = new AccountOperationDTO();
        BeanUtils.copyProperties(accountOperation, accountOperationDTO);
        return accountOperationDTO;
    }

}

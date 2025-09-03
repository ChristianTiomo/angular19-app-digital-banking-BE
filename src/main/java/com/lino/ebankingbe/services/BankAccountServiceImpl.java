package com.lino.ebankingbe.services;

import com.lino.ebankingbe.dtos.*;
import com.lino.ebankingbe.entities.*;
import com.lino.ebankingbe.enums.OperationType;
import com.lino.ebankingbe.exceptions.BalanceNotSufficientException;
import com.lino.ebankingbe.exceptions.BankAccountNotFoundException;
import com.lino.ebankingbe.exceptions.CustomerNotFoundException;
import com.lino.ebankingbe.mappers.BankAccountMapperImpl;
import com.lino.ebankingbe.repositories.AccountOperationRepository;
import com.lino.ebankingbe.repositories.BankAccountRepository;
import com.lino.ebankingbe.repositories.CustomerRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
@Transactional
@Slf4j
public class BankAccountServiceImpl implements BankAccountService {

    private AccountOperationRepository accountOperationRepository;
    private CustomerRepository customerRepository;
    private BankAccountRepository bankAccountRepository;
    private BankAccountMapperImpl dtoMapper;

    @Override
    public List<CustomerDTO> listCustomers() {
        log.info("Saving customers list");
        List<Customer> customerList = customerRepository.findAll();
        List<CustomerDTO> customerDTOList;
        customerDTOList = customerList.stream()
                .map(customer -> dtoMapper.toCustomerDTO(customer))
                .collect(Collectors.toList());
       /* customerList.forEach(customer -> {
            CustomerDTO customerDTO = dtoMapper.toCustomerDTO(customer);
            customerDTOList.add(customerDTO);
        });*/
        return customerDTOList;
    }

    @Override
    public CustomerDTO customerById(Long customerId) throws CustomerNotFoundException {
        log.info("Getting customer with id {}", customerId);
        CustomerDTO customerDTO;
        customerDTO = dtoMapper.toCustomerDTO(customerRepository.findById(customerId).orElseThrow(()-> new CustomerNotFoundException("Customer not found")));
        return customerDTO;
    }
    @Override
    public CustomerDTO saveCustomer(CustomerDTO customerDTO) {
        log.info("Saving customer with id {}", customerDTO.getId());
        Customer customer = dtoMapper.toCustomer(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return dtoMapper.toCustomerDTO(savedCustomer);
    }

    @Override
    public CustomerDTO updateCustomer(Long customerId, CustomerDTO customerDTO) throws CustomerNotFoundException {
        log.info("Updating customer with id {}", customerId);
        Customer customer = customerRepository.findById(customerId).orElseThrow(()-> new CustomerNotFoundException("Customer not found"));
        customer.setName(customerDTO.getName());
        customer.setEmail(customerDTO.getEmail());
        customer.setId(customerId);
        return dtoMapper.toCustomerDTO(customer);
    }

    @Override
    public void deleteCustomer(Long customerId) {
        log.info("Deleting customer with id {}", customerId);
        customerRepository.deleteById(customerId);

    }

    @Override
    public List<CustomerDTO> searchCustomers(String keyword) {
        List<CustomerDTO> customerDTOS;
        customerDTOS = customerRepository.searchCustomers(keyword).stream()
                .map(customer -> dtoMapper.toCustomerDTO(customer)).collect(Collectors.toList());
        return customerDTOS;
    }

    @Override
    public CurrentAccountDTO saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException {
        CurrentAccount currentAccount = new CurrentAccount();

        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer with id " + customerId + " not found");
        } else {
            currentAccount.setId(UUID.randomUUID().toString());
            currentAccount.setBalance(initialBalance);
            currentAccount.setCreationDate(new Date());
            currentAccount.setCustomer(customer);
            currentAccount.setOverdraft(overDraft);

           CurrentAccount saveBankAccount = bankAccountRepository.save(currentAccount);
           return dtoMapper.toCurrentAccountDTO(saveBankAccount);
        }
    }

    @Override
    public SavingAccountDTO saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException {
        SavingAccount savingAccount = new SavingAccount();

        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer with id " + customerId + " not found");
        } else {
            savingAccount.setId(UUID.randomUUID().toString());
            savingAccount.setBalance(initialBalance);
            savingAccount.setCreationDate(new Date());
            savingAccount.setCustomer(customer);
            savingAccount.setInterestRate(interestRate);
            SavingAccount savedBankAccount = bankAccountRepository.save(savingAccount);

            return dtoMapper.toSavingBankAccountDTO(savedBankAccount);
        }
    }


    @Override
    public BankAccountDTO bankAccountById(String accountId) throws BankAccountNotFoundException {
        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                                                       .orElseThrow(() -> new BankAccountNotFoundException("Bank account with id " + accountId + " not found"));
            if(bankAccount instanceof SavingAccount){
                return dtoMapper.toSavingBankAccountDTO((SavingAccount) bankAccount) ;
            }
            else {
                return dtoMapper.toCurrentAccountDTO((CurrentAccount) bankAccount) ;
         }
    }

    @Override
    public List<BankAccountDTO> listBankAccounts() {

        List<BankAccount> bankAccountList = bankAccountRepository.findAll();
        List<BankAccountDTO> listBankAccountDTO = bankAccountList.stream().map(account->{
            if(account instanceof SavingAccount){
               return dtoMapper.toSavingBankAccountDTO((SavingAccount) account) ;
            }else{
                return dtoMapper.toCurrentAccountDTO((CurrentAccount) account) ;
            }
        }).collect(Collectors.toList());
        return listBankAccountDTO;
    }

    @Override
    public List<AccountOperationDTO> listOperationsByIdAccount(String idAccount) {
        List<AccountOperation> accountOperations = accountOperationRepository.findByBankAccount_Id(idAccount);
        return accountOperations.stream().map(operation -> dtoMapper.toAccountOperationDTO(operation)
        ).collect(Collectors.toList());
    }


    @Override
    public AccountOperationDTO debit(String accountId, double amount, String description) throws BankAccountNotFoundException, BalanceNotSufficientException {
        BankAccount bankAccount = bankAccountRepository.findById(accountId).orElse(null);
        if (bankAccount == null) {
            throw new BankAccountNotFoundException("Bank account with id " + accountId + " not found");
        } else {
            if (bankAccount.getBalance() < amount) {
                throw new BalanceNotSufficientException("Balance not sufficient");
            } else {
                AccountOperation accountOperation = new AccountOperation();
                accountOperation.setAmount(amount);
                accountOperation.setDescription(description);
                accountOperation.setOperationDate(new Date());
                accountOperation.setOperationType(OperationType.DEBIT);
                accountOperationRepository.save(accountOperation);

                bankAccount.setBalance(bankAccount.getBalance() - amount);
                bankAccountRepository.save(bankAccount);
            }
        }
        return null;
    }

    @Override
    public AccountOperationDTO credit(String accountId, double amount, String description) throws BankAccountNotFoundException {
        BankAccount bankAccount = bankAccountRepository.findById(accountId).orElse(null);
        if (bankAccount == null) {
            throw new BankAccountNotFoundException("Bank account with id " + accountId + " not found");
        } else {

            AccountOperation accountOperation = new AccountOperation();
            accountOperation.setAmount(amount);
            accountOperation.setDescription(description);
            accountOperation.setOperationDate(new Date());
            accountOperation.setOperationType(OperationType.DEBIT);
            accountOperationRepository.save(accountOperation);

            bankAccount.setBalance(bankAccount.getBalance() + amount);
            bankAccountRepository.save(bankAccount);
        }
        return null;
    }

    @Override
    public void transfer(String fromAccountId, String toAccountId, double amount) throws BalanceNotSufficientException, BankAccountNotFoundException {
        debit(fromAccountId, amount,"Tranfer To" + toAccountId);
        credit(toAccountId, amount,"Transfer From" + fromAccountId);
    }

   /* @Override
    public AccountHistoryDTO getAccountHistory(String accountId, int pageNumber, int pageSize) throws BankAccountNotFoundException {
     BankAccount bankAccount = bankAccountRepository.findById(accountId).orElse(null);
     if (bankAccount == null) {throw new BankAccountNotFoundException("Bank account with id " + accountId + " not found");}
     Page<AccountOperation> accountOperations =  accountOperationRepository.findByBankAccountIdOrderByOperationDateDesc(accountId, PageRequest.of(pageNumber,pageSize) );
     AccountHistoryDTO accountHistoryDTO = new AccountHistoryDTO();

     List<AccountOperationDTO> accountOperationDTO = accountOperations.getContent().stream().map(operation -> dtoMapper.toAccountOperationDTO(operation)).collect(Collectors.toList());
     accountHistoryDTO.setAccountOperationDTOS(accountOperationDTO);
     accountHistoryDTO.setAccountId(bankAccount.getId());
     accountHistoryDTO.setBalance(bankAccount.getBalance());
     accountHistoryDTO.setPageSize(accountOperations.getSize());
     accountHistoryDTO.setCurrentPage(accountOperations.getNumber());
     accountHistoryDTO.setTotalPages(accountOperations.getTotalPages());
     return accountHistoryDTO;
    }*/

    @Override
    public AccountHistoryDTO getAccountHistory(String accountId, int page, int size) throws BankAccountNotFoundException {
        BankAccount bankAccount=bankAccountRepository.findById(accountId).orElse(null);
        if(bankAccount==null) throw new BankAccountNotFoundException("Account not Found");
        Page<AccountOperation> accountOperations = accountOperationRepository.findByBankAccount_IdOrderByOperationDateDesc(accountId, PageRequest.of(page, size));
        AccountHistoryDTO accountHistoryDTO=new AccountHistoryDTO();
        List<AccountOperationDTO> accountOperationDTOS = accountOperations.getContent().stream().map(op -> dtoMapper.toAccountOperationDTO(op)).collect(Collectors.toList());
        accountHistoryDTO.setAccountOperationDTOS(accountOperationDTOS);
        accountHistoryDTO.setAccountId(bankAccount.getId());
        accountHistoryDTO.setBalance(bankAccount.getBalance());
        accountHistoryDTO.setCurrentPage(page);
        accountHistoryDTO.setPageSize(size);
        accountHistoryDTO.setTotalPages(accountOperations.getTotalPages());
        return accountHistoryDTO;
    }

   /* public AccountHistoryDTO getAccountHistory(String accountId, int pageNumber, int pageSize) throws BankAccountNotFoundException {

        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(() -> new BankAccountNotFoundException("Bank account with id " + accountId + " not found"));

        Page<AccountOperation> accountOperations =
                accountOperationRepository.findByBankAccountIdOrderByOperationDateDesc(
                        accountId, PageRequest.of(pageNumber, pageSize)
                );

        AccountHistoryDTO dto = new AccountHistoryDTO();
        dto.setAccountOperationDTOS(
                accountOperations.getContent().stream()
                        .map(dtoMapper::toAccountOperationDTO)
                        .collect(Collectors.toList())
        );
        dto.setAccountId(bankAccount.getId());
        dto.setBalance(bankAccount.getBalance());

        // Usa i valori presi dalla Page per coerenza
        dto.setPageSize(accountOperations.getSize());           // o pageSize
        dto.setCurrentPage(accountOperations.getNumber());      // 0-based
        dto.setTotalPages(accountOperations.getTotalPages());

        // opzionale ma utile
        // dto.setTotalElements(accountOperations.getTotalElements());

        return dto;
    }*/

}


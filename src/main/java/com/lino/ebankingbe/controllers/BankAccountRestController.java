package com.lino.ebankingbe.controllers;

import com.lino.ebankingbe.dtos.*;
import com.lino.ebankingbe.exceptions.BalanceNotSufficientException;
import com.lino.ebankingbe.exceptions.BankAccountNotFoundException;
import com.lino.ebankingbe.services.BankAccountService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping
@CrossOrigin("*")
public class BankAccountRestController {

    @Autowired
    private BankAccountService bankAccountService;

    @GetMapping("/accounts")
    public List<BankAccountDTO> getListBankAccounts() {
        return bankAccountService.listBankAccounts();
    }

    @GetMapping("/accounts/{accountId}")
    public BankAccountDTO getBankAccountById(@PathVariable String accountId) throws BankAccountNotFoundException {
        return bankAccountService.bankAccountById(accountId);
    }

   /* @PostMapping("/accounts/credit")
    public CreditDTO credit(@RequestBody CreditDTO creditDTO) throws BankAccountNotFoundException {
        this.bankAccountService.credit(creditDTO.getAccountId(),creditDTO.getAmount(),creditDTO.getDescription());
        return creditDTO;
    }

    @PostMapping("/accounts/debit")
    public DebitDTO debit(@RequestBody DebitDTO debitDTO) throws BankAccountNotFoundException, BalanceNotSufficientException {
        this.bankAccountService.debit(debitDTO.getAccountId(),debitDTO.getAmount(),debitDTO.getDescription());
        return debitDTO;
    }*/

    @PostMapping("/accounts/credit")
    public AccountOperationDTO credit(@RequestBody CreditDTO creditDTO) throws BankAccountNotFoundException {
        return bankAccountService.credit(creditDTO.getAccountId(), creditDTO.getAmount(), creditDTO.getDescription());
    }

    @PostMapping("/accounts/debit")
    public AccountOperationDTO debit(@RequestBody DebitDTO debitDTO) throws BankAccountNotFoundException, BalanceNotSufficientException {
        return bankAccountService.debit(debitDTO.getAccountId(), debitDTO.getAmount(), debitDTO.getDescription());
    }


    @PostMapping("/accounts/transfer")
    public void transfer(@RequestBody TransferRquestDTO transferRquestDTO) throws BankAccountNotFoundException, BalanceNotSufficientException {
        this.bankAccountService.transfer(transferRquestDTO.getAccountSource(),transferRquestDTO.getAccountDestination(),transferRquestDTO.getAmount());
    }
}

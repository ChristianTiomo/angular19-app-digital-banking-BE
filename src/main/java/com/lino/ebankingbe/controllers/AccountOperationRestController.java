package com.lino.ebankingbe.controllers;

import com.lino.ebankingbe.dtos.AccountHistoryDTO;
import com.lino.ebankingbe.dtos.AccountOperationDTO;
import com.lino.ebankingbe.dtos.BankAccountDTO;
import com.lino.ebankingbe.exceptions.BankAccountNotFoundException;
import com.lino.ebankingbe.services.BankAccountService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@Slf4j
@RestController
@RequestMapping
@CrossOrigin("*")
public class AccountOperationRestController {

    @Autowired
    private BankAccountService bankAccountService;

    @GetMapping("/accounts/{id}/operations")
    List<AccountOperationDTO>  getOperationList(@PathVariable(name ="id") String idAccount){
       return bankAccountService.listOperationsByIdAccount(idAccount);
  }

    /*@GetMapping("/accounts/{id}/pageOperations")
    AccountHistoryDTO getAccountHistory(@PathVariable(name ="id") String accountId,
                                        @RequestParam(name="totalPages", defaultValue = "0") int pageNumber,
                                        @RequestParam(name="pageSize", defaultValue = "5") int pageSize) throws BankAccountNotFoundException {
        return bankAccountService.getAccountHistory(accountId,pageNumber,pageSize);
    }*/

    @GetMapping("/accounts/{accountId}/pageOperations")
    public AccountHistoryDTO getAccountHistory(
            @PathVariable String accountId,
            @RequestParam(name="page",defaultValue = "0") int page,
            @RequestParam(name="size",defaultValue = "5")int size) throws BankAccountNotFoundException {
        return bankAccountService.getAccountHistory(accountId,page,size);
    }
}

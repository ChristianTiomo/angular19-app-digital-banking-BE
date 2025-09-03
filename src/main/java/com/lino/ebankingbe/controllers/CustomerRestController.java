package com.lino.ebankingbe.controllers;

import com.lino.ebankingbe.dtos.CustomerDTO;
import com.lino.ebankingbe.entities.Customer;
import com.lino.ebankingbe.exceptions.CustomerNotFoundException;
import com.lino.ebankingbe.services.BankAccountService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor @Slf4j
@RestController
@RequestMapping
@CrossOrigin("*")
public class CustomerRestController {

    private BankAccountService  bankAccountService;

    @GetMapping("/customers")
    List<CustomerDTO> getAllCustomers(){
        return bankAccountService.listCustomers();
    }

    @GetMapping("/customers/{id}")
    CustomerDTO getCustomerById(@PathVariable("id") Long customerId) throws CustomerNotFoundException {
        return bankAccountService.customerById(customerId);
    }

    @PostMapping("/customers")
    CustomerDTO createCustomer(@RequestBody CustomerDTO customerDTO) {
        return bankAccountService.saveCustomer(customerDTO);
    }

    @DeleteMapping("/customers/{customerId}")
    void deleteCustomer(@PathVariable Long customerId){
         bankAccountService.deleteCustomer(customerId);
    }

    @PutMapping("/customers/{customerId}")
    CustomerDTO updateCustomer(@PathVariable Long customerId, @RequestBody CustomerDTO customerDTO) throws CustomerNotFoundException {
        return bankAccountService.updateCustomer(customerId, customerDTO);
    }

    @GetMapping("/customers/search")
    public List<CustomerDTO> searchCustomers(
            @RequestParam(name = "keyword", defaultValue = "") String keyword) {
        return bankAccountService.searchCustomers("%" + keyword + "%");
    }
}

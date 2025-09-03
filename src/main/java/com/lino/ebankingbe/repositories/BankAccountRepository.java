package com.lino.ebankingbe.repositories;

import com.lino.ebankingbe.entities.BankAccount;
import com.lino.ebankingbe.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount,String> {
}

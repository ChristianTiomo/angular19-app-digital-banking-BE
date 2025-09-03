package com.lino.ebankingbe.repositories;

import com.lino.ebankingbe.entities.AccountOperation;
import com.lino.ebankingbe.entities.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountOperationRepository extends JpaRepository<AccountOperation,Long> {
    List<AccountOperation> findByBankAccount_Id(String bankAccountId);

  //  Page<AccountOperation> findByBankAccountIdOrderByOperationDateDesc(String bankAccountId, Pageable  pageable);
    Page<AccountOperation> findByBankAccount_IdOrderByOperationDateDesc(String bankAccountId, Pageable  pageable);


}

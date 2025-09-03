package com.lino.ebankingbe.repositories;

import com.lino.ebankingbe.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

    List<Customer> findByNameContains(String keyword);

    List<Customer> searchCustomerByNameContains(String keyword);

    @Query("SELECT c FROM Customer c WHERE c.name LIKE :kwd OR c.email LIKE :kwd")
    List<Customer> searchCustomers(@Param("kwd") String keyword);
}
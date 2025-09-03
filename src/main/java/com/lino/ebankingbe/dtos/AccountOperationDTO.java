package com.lino.ebankingbe.dtos;

import com.lino.ebankingbe.entities.BankAccount;
import com.lino.ebankingbe.enums.OperationType;
import lombok.Data;


import java.io.Serializable;
import java.util.Date;
@Data
public class AccountOperationDTO implements Serializable {
    private Long id;
    private Date operationDate;
    private double amount;
    private OperationType operationType;
    //private BankAccount bankAccount;
    private String description;
}

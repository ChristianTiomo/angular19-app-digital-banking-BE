package com.lino.ebankingbe.dtos;
import com.lino.ebankingbe.enums.AccountStatus;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
public class SavingAccountDTO extends BankAccountDTO {
    private String id;
    private double balance;
    private Date creationDate;
    private AccountStatus accountStatus;
    private CustomerDTO customerDTO;
    private double interestRate;

}

package com.lino.ebankingbe.dtos;

import com.lino.ebankingbe.enums.AccountStatus;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class BankAccountDTO {
    private String accountType;
}

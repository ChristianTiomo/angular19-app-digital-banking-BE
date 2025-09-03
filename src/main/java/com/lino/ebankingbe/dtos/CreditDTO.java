package com.lino.ebankingbe.dtos;

import lombok.Data;

import java.io.Serializable;

@Data
public class CreditDTO implements Serializable {
    private String accountId;
    private double amount;
    private String description;
}

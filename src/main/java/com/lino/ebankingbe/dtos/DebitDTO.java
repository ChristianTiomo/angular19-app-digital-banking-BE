package com.lino.ebankingbe.dtos;

import lombok.Data;

import java.io.Serializable;

@Data
public class DebitDTO implements Serializable {
    private String accountId;
    private double amount;
    private String description;
}

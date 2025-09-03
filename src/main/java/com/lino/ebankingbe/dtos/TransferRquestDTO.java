package com.lino.ebankingbe.dtos;

import lombok.Data;

import java.io.Serializable;

@Data
public class TransferRquestDTO implements Serializable {
    private String accountSource;
    private String accountDestination;
    private double amount;
}

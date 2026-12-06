package net.essadiki.bankaccountservice2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddAccountRequestDTO {

    private BigDecimal initialBalance;
    private String currency;
}
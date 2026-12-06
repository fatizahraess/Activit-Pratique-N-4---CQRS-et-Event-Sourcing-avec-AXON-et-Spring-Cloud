package net.essadiki.bankaccountservice2.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditAccountRequestDTO {

    private BigDecimal amount;
}
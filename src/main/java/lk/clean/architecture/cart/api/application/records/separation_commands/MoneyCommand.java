package lk.clean.architecture.cart.api.application.records.separation_commands;

import java.math.BigDecimal;

public record MoneyCommand(
        BigDecimal amount,
        String currency
) {
    public MoneyCommand{
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Invalid Money Amount");
        }
        if(currency == null || currency.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid Money Currency");
        }
    }
}

package br.com.zenon.model;

import java.math.BigDecimal;
import java.util.Objects;

public record TransactionCustomer(String name, BigDecimal oldBalance, BigDecimal newBalance) {

    public TransactionCustomer {
        Objects.requireNonNull(name);
        Objects.requireNonNull(oldBalance);
        Objects.requireNonNull(newBalance);

        if(name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        if(oldBalance.signum() < 0) throw new IllegalArgumentException("Old balance cannot be negative");
        if(newBalance.signum() < 0) throw new IllegalArgumentException("New balance cannot be negative");
    }
}

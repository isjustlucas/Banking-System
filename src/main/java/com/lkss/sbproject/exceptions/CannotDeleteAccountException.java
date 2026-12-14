package com.lkss.sbproject.exceptions;

import java.math.BigDecimal;

public class CannotDeleteAccountException extends RuntimeException {
    public CannotDeleteAccountException(Long id, BigDecimal balance) {
        super("Can't delete account [id :  " + id + "] with balance greater than 0 [balance = " + balance + "]");
    }
}

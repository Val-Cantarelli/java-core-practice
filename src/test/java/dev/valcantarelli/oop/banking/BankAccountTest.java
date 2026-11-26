package dev.valcantarelli.oop.banking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void shouldCreateAccountWithValidArguments(){
        String owner = "Maria";
        double balance = 2500.0;

        BankAccount account = new BankAccount(owner, balance);

        assertEquals(owner,account.getOwner());
        assertEquals(balance,account.getBalance());
    }

    @Test
    void shouldThrowExceptionBalanceNegative(){
        String owner = "Maria";
        double balance = -25000.0;

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,() -> new BankAccount(owner,balance));
    }


}
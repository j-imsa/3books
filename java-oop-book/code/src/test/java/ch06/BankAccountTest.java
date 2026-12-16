package ch06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BankAccountTest {
    private final BankAccount account = new BankAccount("Sara");

    @Test
    void depositIncreasesBalance() {
        account.deposit(500);
        account.deposit(250);
        assertEquals(750, account.getBalance());
    }

    @Test
    void rejectsNonPositiveDeposit() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertEquals(0, account.getBalance());
    }
}

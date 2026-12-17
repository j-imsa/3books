package testing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WalletTest {
    @Test
    void withdrawReducesBalance() {
        Wallet wallet = new Wallet(100);

        boolean done = wallet.withdraw(30);

        assertTrue(done);
        assertEquals(70, wallet.getBalance());
    }

    @Test
    void canWithdrawEverything() {
        Wallet wallet = new Wallet(100);

        boolean done = wallet.withdraw(100);

        assertTrue(done);
        assertEquals(0, wallet.getBalance());
    }

    @Test
    void cannotWithdrawMoreThanBalance() {
        Wallet wallet = new Wallet(100);

        boolean done = wallet.withdraw(101);

        assertFalse(done);
        assertEquals(100, wallet.getBalance());
    }
}

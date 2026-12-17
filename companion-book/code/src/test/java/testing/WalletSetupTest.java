package testing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WalletSetupTest {
    private Wallet wallet;

    @BeforeEach
    void startWithOneHundred() {
        wallet = new Wallet(100);
    }

    @Test
    void depositAddsToBalance() {
        wallet.deposit(50);
        assertEquals(150, wallet.getBalance());
    }

    @Test
    void withdrawReducesBalance() {
        wallet.withdraw(30);
        assertEquals(70, wallet.getBalance());
    }
}

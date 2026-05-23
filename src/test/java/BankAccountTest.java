import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {

    @Test
    void minBalanceValidation_preventsWithdrawingBelowMin() {
        BankAccount acc = new BankAccount(100.0, 50.0);
        boolean result = acc.withdraw(60.0); // would leave 40 < min
        assertFalse(result);
        assertEquals(100.0, acc.getBalance(), 0.001);
    }

    @Test
    void invalidWithdrawal_negativeOrTooLargeFails() {
        BankAccount acc = new BankAccount(100.0, 0.0);
        assertFalse(acc.withdraw(-10.0));
        assertFalse(acc.withdraw(200.0));
        assertEquals(100.0, acc.getBalance(), 0.001);
    }

    @Test
    void successfulTransaction_depositAndWithdraw() {
        BankAccount acc = new BankAccount(50.0, 10.0);
        assertTrue(acc.deposit(25.0));
        assertEquals(75.0, acc.getBalance(), 0.001);
        assertTrue(acc.withdraw(30.0)); // leaves 45 >= min(10)
        assertEquals(45.0, acc.getBalance(), 0.001);
    }
}



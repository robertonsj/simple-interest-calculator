package test.java.com.dossantos.simpleinterest;

import main.java.com.dossantos.simpleinterest.Money;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

 class MoneyTest {

    @Test
    void shouldAddMoneyCorrectly() {
        Money amountOne = Money.of("100.00");
        Money amountTwo = Money.of("50.00");

        Money result = amountOne.add(amountTwo);

        assertEquals(Money.of("150.00"), result);
    }
}

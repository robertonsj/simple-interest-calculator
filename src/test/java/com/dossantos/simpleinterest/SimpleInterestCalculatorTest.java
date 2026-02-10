package test.java.com.dossantos.simpleinterest;

import main.java.com.dossantos.simpleinterest.Money;
import main.java.com.dossantos.simpleinterest.SimpleInterestCalculator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SimpleInterestCalculatorTest {

    @Test
    void shouldHoldingDefaultValues(){
        SimpleInterestCalculator cal = new SimpleInterestCalculator(
                Money.of("4500.00"),
                "7.5"
        );

        assertEquals(new BigDecimal("0.075"), cal.getAnnualInterestRate());
    }

    @Test
    void shouldCalculateSimpleInterest() {
        SimpleInterestCalculator calculator = new SimpleInterestCalculator(
                Money.of("4500.00"),
                "7.5"
        );
        Money result = calculator.calculateTotalValue(3);

        assertEquals(Money.of("5512.50"), result);
    }

    @Test
    void shouldThrowExceptionForNegativeYears() {
        SimpleInterestCalculator calculator = new SimpleInterestCalculator(
                Money.of("4500.00"),
                "7.5"
        );

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateTotalValue(-1));

    }


    void shouldCalculatorHandleEqualZeroYears() {
        SimpleInterestCalculator calculator = new SimpleInterestCalculator(
                Money.of("4500.00"),
                "7.5"
        );

        Money total = calculator.calculateTotalValue(0);

        assertEquals(Money.of("4500.00"), total);
    }
}

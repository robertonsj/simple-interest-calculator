package main.java.com.dossantos.simpleinterest;

import java.math.BigDecimal;
import java.math.MathContext;

public class SimpleInterestCalculator {
    private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);
    private final Money principal;
    private final BigDecimal annualInterestRate;

    public SimpleInterestCalculator(
            Money principal,
            String interestRatePercentage
    ){
        this.principal = principal;
        this.annualInterestRate = new BigDecimal(interestRatePercentage)
                .divide(ONE_HUNDRED, MathContext.DECIMAL64);
    }


    public Money calculateTotalValue(int years) {

        if(years < 0) throw new IllegalArgumentException("Years must be non-negative.");

        BigDecimal yearsBD = BigDecimal.valueOf(years);

        Money interestAmount = principal
                .multiply(annualInterestRate)
                .multiply(yearsBD);

        return principal.add(interestAmount);
    }

    // Just for simple assignment test purpose
    public BigDecimal getAnnualInterestRate() {
        return annualInterestRate;
    }

}

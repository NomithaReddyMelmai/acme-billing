package com.acme.billing.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Sales tax rules. The storefront uses this too, so a cart and its invoice always agree. */
public class TaxCalculator {

    private static final BigDecimal STANDARD_RATE = new BigDecimal("0.10");
    private static final BigDecimal TAX_FREE_LIMIT = new BigDecimal("20.00");

    /** Orders below 20.00 are tax free; all others pay 10 percent. */
    public BigDecimal taxFor(BigDecimal subtotal) {
        if (subtotal.compareTo(TAX_FREE_LIMIT) < 0) {
            return BigDecimal.ZERO.setScale(2);
        }
        return subtotal.multiply(STANDARD_RATE).setScale(2, RoundingMode.HALF_UP);
    }
}

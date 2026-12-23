package io.github.logeshlodi.cucumber.support;

import java.math.BigDecimal;
import java.util.Currency;

/** A value built from two capture groups: an amount and an ISO currency code. */
public record Money(BigDecimal amount, Currency currency) {
}

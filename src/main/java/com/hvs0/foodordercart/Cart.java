package com.hvs0.foodordercart;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A shopping cart for a food ordering app. Prices are kept in {@link BigDecimal}
 * and tax is rounded to the cent.
 */
public class Cart {

    /** Tax rate applied to the subtotal, for example 0.08 for 8%. */
    private final BigDecimal taxRate;
    private final Map<String, Integer> quantities = new LinkedHashMap<>();
    private final Map<String, BigDecimal> prices = new LinkedHashMap<>();

    public Cart(BigDecimal taxRate) {
        if (taxRate.signum() < 0) {
            throw new IllegalArgumentException("Tax rate cannot be negative");
        }
        this.taxRate = taxRate;
    }

    /**
     * Adds {@code quantity} portions of a dish at {@code unitPrice}. If the dish is
     * already in the cart, its quantity grows and its price is unchanged.
     */
    public void add(String dish, BigDecimal unitPrice, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (unitPrice.signum() < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        prices.putIfAbsent(dish, unitPrice);
        quantities.merge(dish, quantity, Integer::sum);
    }

    /** Removes a dish entirely. Returns false if it was not in the cart. */
    public boolean remove(String dish) {
        prices.remove(dish);
        return quantities.remove(dish) != null;
    }

    public BigDecimal subtotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<String, Integer> e : quantities.entrySet()) {
            total = total.add(prices.get(e.getKey()).multiply(BigDecimal.valueOf(e.getValue())));
        }
        return total;
    }

    /** Tax on the subtotal, rounded half-up to the cent. */
    public BigDecimal tax() {
        return subtotal().multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
    }

    /** Subtotal plus tax. */
    public BigDecimal total() {
        return subtotal().add(tax());
    }

    public Map<String, Integer> lines() {
        return Map.copyOf(quantities);
    }
}

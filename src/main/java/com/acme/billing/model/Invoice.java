package com.acme.billing.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class Invoice implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final String UNPAID = "UNPAID";
    public static final String PAID = "PAID";

    private final int id;
    private final int orderId;
    private final String customer;
    private final BigDecimal subtotal;
    private final BigDecimal tax;
    private final BigDecimal total;
    private final String status;
    private final Timestamp createdAt;

    public Invoice(int id, int orderId, String customer, BigDecimal subtotal, BigDecimal tax,
                   BigDecimal total, String status, Timestamp createdAt) {
        this.id = id;
        this.orderId = orderId;
        this.customer = customer;
        this.subtotal = subtotal;
        this.tax = tax;
        this.total = total;
        this.status = status;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }

    public int getOrderId() { return orderId; }

    public String getCustomer() { return customer; }

    public BigDecimal getSubtotal() { return subtotal; }

    public BigDecimal getTax() { return tax; }

    public BigDecimal getTotal() { return total; }

    public String getStatus() { return status; }

    public Timestamp getCreatedAt() { return createdAt; }

    public boolean isPaid() { return PAID.equals(status); }
}

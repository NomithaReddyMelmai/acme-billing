package com.acme.billing.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class Payment implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int id;
    private final int invoiceId;
    private final String customer;
    private final BigDecimal amount;
    private final String method;
    private final Timestamp paidAt;

    public Payment(int id, int invoiceId, String customer, BigDecimal amount, String method, Timestamp paidAt) {
        this.id = id;
        this.invoiceId = invoiceId;
        this.customer = customer;
        this.amount = amount;
        this.method = method;
        this.paidAt = paidAt;
    }

    public int getId() { return id; }

    public int getInvoiceId() { return invoiceId; }

    public String getCustomer() { return customer; }

    public BigDecimal getAmount() { return amount; }

    public String getMethod() { return method; }

    public Timestamp getPaidAt() { return paidAt; }
}

package com.acme.billing.service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import com.acme.billing.dao.InvoiceDao;
import com.acme.billing.db.Database;
import com.acme.billing.model.Invoice;
import com.acme.billing.model.Payment;

/** Billing operations. createInvoice is called by the storefront at checkout. */
public class InvoiceService {

    private static final List<String> PAYMENT_METHODS = Arrays.asList("CARD", "BANK_TRANSFER");

    private final InvoiceDao invoices = new InvoiceDao();
    private final TaxCalculator taxCalculator = new TaxCalculator();

    /** Adds an unpaid invoice inside the caller's transaction and returns its number. */
    public int createInvoice(Connection connection, int orderId, String customer, BigDecimal subtotal)
            throws SQLException {
        return invoices.insert(connection, orderId, customer, subtotal, taxCalculator.taxFor(subtotal));
    }

    public List<Invoice> listInvoices() throws SQLException {
        return invoices.findAll();
    }

    public Invoice getInvoice(int id) throws SQLException {
        return invoices.findById(id);
    }

    public List<Payment> listPayments() throws SQLException {
        return invoices.findPayments();
    }

    /** Pays an invoice in full. Paying it twice has no effect. */
    public void pay(int invoiceId, String method) throws SQLException {
        if (!PAYMENT_METHODS.contains(method)) {
            throw new IllegalArgumentException("Unknown payment method");
        }
        try (Connection connection = Database.connect()) {
            connection.setAutoCommit(false);
            if (invoices.markPaid(connection, invoiceId)) {
                invoices.insertPayment(connection, invoiceId, method);
            }
            connection.commit();
        }
    }

    public BigDecimal outstandingTotal() throws SQLException {
        return listInvoices().stream()
                .filter(invoice -> !invoice.isPaid())
                .map(Invoice::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

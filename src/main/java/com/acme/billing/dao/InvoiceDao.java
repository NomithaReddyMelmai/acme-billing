package com.acme.billing.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.acme.billing.db.Database;
import com.acme.billing.model.Invoice;
import com.acme.billing.model.Payment;

public class InvoiceDao {

    /** Runs on the caller's connection, so an order and its invoice are saved together. */
    public int insert(Connection connection, int orderId, String customer, BigDecimal subtotal, BigDecimal tax)
            throws SQLException {
        String sql = "INSERT INTO invoices (order_id, customer, subtotal, tax, total, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, orderId);
            statement.setString(2, customer);
            statement.setBigDecimal(3, subtotal);
            statement.setBigDecimal(4, tax);
            statement.setBigDecimal(5, subtotal.add(tax));
            statement.setString(6, Invoice.UNPAID);
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                keys.next();
                return keys.getInt(1);
            }
        }
    }

    public List<Invoice> findAll() throws SQLException {
        List<Invoice> invoices = new ArrayList<>();
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM invoices ORDER BY id DESC");
             ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                invoices.add(toInvoice(rows));
            }
        }
        return invoices;
    }

    /** Returns null when there is no such invoice. */
    public Invoice findById(int id) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM invoices WHERE id = ?")) {
            statement.setInt(1, id);
            try (ResultSet rows = statement.executeQuery()) {
                return rows.next() ? toInvoice(rows) : null;
            }
        }
    }

    /** Returns false when the invoice was already paid or does not exist. */
    public boolean markPaid(Connection connection, int id) throws SQLException {
        String sql = "UPDATE invoices SET status = 'PAID' WHERE id = ? AND status = 'UNPAID'";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() == 1;
        }
    }

    public void insertPayment(Connection connection, int invoiceId, String method) throws SQLException {
        String sql = "INSERT INTO payments (invoice_id, amount, method) SELECT id, total, ? FROM invoices WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, method);
            statement.setInt(2, invoiceId);
            statement.executeUpdate();
        }
    }

    public List<Payment> findPayments() throws SQLException {
        String sql = "SELECT p.id, p.invoice_id, i.customer, p.amount, p.method, p.paid_at "
                + "FROM payments p JOIN invoices i ON i.id = p.invoice_id ORDER BY p.id DESC";
        List<Payment> payments = new ArrayList<>();
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                payments.add(new Payment(rows.getInt("id"), rows.getInt("invoice_id"), rows.getString("customer"),
                        rows.getBigDecimal("amount"), rows.getString("method"), rows.getTimestamp("paid_at")));
            }
        }
        return payments;
    }

    private Invoice toInvoice(ResultSet rows) throws SQLException {
        return new Invoice(rows.getInt("id"), rows.getInt("order_id"), rows.getString("customer"),
                rows.getBigDecimal("subtotal"), rows.getBigDecimal("tax"), rows.getBigDecimal("total"),
                rows.getString("status"), rows.getTimestamp("created_at"));
    }
}

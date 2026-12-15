package com.acme.billing.web;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.acme.billing.service.InvoiceService;

/** Page 1: billing summary. */
public class HomeServlet extends HttpServlet {

    private final InvoiceService invoiceService = new InvoiceService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("invoiceCount", invoiceService.listInvoices().size());
            request.setAttribute("paymentCount", invoiceService.listPayments().size());
            request.setAttribute("outstanding", invoiceService.outstandingTotal());
            request.getRequestDispatcher("/WEB-INF/jsp/home.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

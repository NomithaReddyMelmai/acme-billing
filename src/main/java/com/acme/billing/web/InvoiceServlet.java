package com.acme.billing.web;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.acme.billing.model.Invoice;
import com.acme.billing.service.InvoiceService;

/** Page 3: one invoice, which can be paid here. */
public class InvoiceServlet extends HttpServlet {

    private final InvoiceService invoiceService = new InvoiceService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Invoice invoice = invoiceService.getInvoice(Integer.parseInt(request.getParameter("id")));
            if (invoice == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "No such invoice");
                return;
            }
            request.setAttribute("invoice", invoice);
            request.getRequestDispatcher("/WEB-INF/jsp/invoice.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid invoice number");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            invoiceService.pay(Integer.parseInt(request.getParameter("id")), request.getParameter("method"));
            response.sendRedirect(request.getContextPath() + "/payments");
        } catch (IllegalArgumentException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid payment");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

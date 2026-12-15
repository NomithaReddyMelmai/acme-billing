# Acme Billing

A small legacy-style Java web application (servlets, JSP, JDBC) for invoices and payments. It is a sample for trying out multi-repository migrations together with **acme-storefront**.

| Page | Address |
|---|---|
| Summary | `/billing/home` |
| Invoices | `/billing/invoices` |
| Invoice and payment | `/billing/invoice?id=1` |
| Payments | `/billing/payments` |

## Run

Needs Java 8 to 17 and Maven.

```bash
mvn install jetty:run
```

Open http://localhost:8182/billing. `install` also publishes the classes that acme-storefront needs to build.

If you run both applications, wait until one is up before starting the other: they open the same database file.

Data is kept in an H2 database at `~/.acme-demo`, shared with acme-storefront. Delete that folder to start over.

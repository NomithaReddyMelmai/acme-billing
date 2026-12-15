package com.acme.billing.web;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import com.acme.billing.db.Database;

/** Prepares the database when the application starts. */
public class StartupListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        try {
            Database.initialise("/billing-schema.sql");
        } catch (Exception e) {
            throw new IllegalStateException("Could not prepare the database", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
    }
}

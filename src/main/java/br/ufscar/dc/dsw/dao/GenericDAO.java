package br.ufscar.dc.dsw.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

abstract public class GenericDAO {

    private static final String DB_DRIVER = getConfig("livraria.db.driver", "LIVRARIA_DB_DRIVER",
            "org.h2.Driver");
    private static final String DB_URL = getConfig("livraria.db.url", "LIVRARIA_DB_URL",
            "jdbc:h2:file:./data/livraria;MODE=MySQL;AUTO_SERVER=TRUE;INIT=RUNSCRIPT FROM 'classpath:schema.sql'");
    private static final String DB_USER = getConfig("livraria.db.user", "LIVRARIA_DB_USER", "sa");
    private static final String DB_PASSWORD = getConfig("livraria.db.password", "LIVRARIA_DB_PASSWORD", "");

    public GenericDAO() {
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    protected Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    private static String getConfig(String propertyName, String envName, String defaultValue) {
        String propertyValue = System.getProperty(propertyName);
        if (propertyValue != null && !propertyValue.isBlank()) {
            return propertyValue;
        }

        String envValue = System.getenv(envName);
        if (envValue != null && !envValue.isBlank()) {
            return envValue;
        }

        return defaultValue;
    }
}

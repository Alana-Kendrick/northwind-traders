package com.pluralsight.data;

import com.pluralsight.models.Supplier;

import javax.sql.DataSource;

public class SupplierDao {
    private final DataSource dataSource;

    public SupplierDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // Every method follows the same five stops: borrow a connection, prepare the
    // SQL, fill the ?, read the rows, and let try-with-resources give the
    // connection back.
    public Supplier getById(int supplierId) {
        String sql = "SELECT SupplierId, CompanyName, ContactName, Country FROM Suppliers WHERE SupplierId = ";
    }
}

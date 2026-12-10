package com.pluralsight.data;

import com.pluralsight.models.Supplier;

import javax.sql.DataSource;

public class SupplierDao {
    private final DataSource dataSource;

    public SupplierDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Supplier getById(int supplierId) {

    }
}

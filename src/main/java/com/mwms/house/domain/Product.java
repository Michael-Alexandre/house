package com.mwms.house.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Product {
    @Id @GeneratedValue
    private Long id;
    
    //identification
    private String sku_str;
    private String gtin_str;
    private String name;
    private String description;

    //dimensions
    private Double length_db;
    private Double width_db;
    private Double height_db;
    private String dimension_unit_str;

    //handling rules
    private boolean requiresInspection_bl;
    private int shelfLifeInDays_int;

    //bpm attributes
    private int category_int;
    private int supplier_int;

    protected Product() {
        // for JPA
    }

    public Product(String sku_str, String gtin_str, String name, String description, Double length_db, Double width_db, Double height_db, String dimension_unit_str, boolean requiresInspection_bl, int shelfLifeInDays_int, int category_int, int supplier_int) {
        this.sku_str = sku_str;
        this.gtin_str = gtin_str;
        this.name = name;
        this.description = description;
        this.length_db = length_db;
        this.width_db = width_db;
        this.height_db = height_db;
        this.dimension_unit_str = dimension_unit_str;
        this.requiresInspection_bl = requiresInspection_bl;
        this.shelfLifeInDays_int = shelfLifeInDays_int;
        this.category_int = category_int;
        this.supplier_int = supplier_int;
    }

    // getters and setters

    public Long getId() {
        return id;
    }

    public String getSku_str() {
        return sku_str;
    }

    public String getGtin_str() {
        return gtin_str;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Double getLength_db() {
        return length_db;
    }

    public Double getWidth_db() {
        return width_db;
    }

    public Double getHeight_db() {
        return height_db;
    }

    public String getDimension_unit_str() {
        return dimension_unit_str;
    }

    public boolean isRequiresInspection_bl() {
        return requiresInspection_bl;
    }

    public int getShelfLifeInDays_int() {
        return shelfLifeInDays_int;
    }

    public int getCategory_int() {
        return category_int;
    }

    public int getSupplier_int() {
        return supplier_int;
    }

    public void setGtin_str(String gtin_str) {
        if (gtin_str != null && gtin_str.length() > 14) {
            throw new IllegalArgumentException("GTIN must be 14 characters or less");
        }
        this.gtin_str = gtin_str;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLength_db(Double length_db) {
        if (length_db == null || length_db.compareTo(0.0) <= 0) {
            throw new IllegalArgumentException("Length must be a positive number");
        }
        this.length_db = length_db;
    }

    public void setWidth_db(Double width_db) {
        if (width_db == null ) {
            throw new IllegalArgumentException("Width cannot be null");
        }
        this.width_db = width_db;
    }

    public void setHeight_db(Double height_db) {
        this.height_db = height_db;
    }

    public void setDimension_unit_str(String dimension_unit_str) {
        if (dimension_unit_str == null || dimension_unit_str.trim().isEmpty()) {
            throw new IllegalArgumentException("Dimension unit cannot be empty");
        }
        this.dimension_unit_str = dimension_unit_str.trim();
    }

    public void setRequiresInspection_bl(boolean requiresInspection_bl) {
        this.requiresInspection_bl = requiresInspection_bl;
    }
}

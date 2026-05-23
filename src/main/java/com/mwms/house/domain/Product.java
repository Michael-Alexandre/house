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
    
}

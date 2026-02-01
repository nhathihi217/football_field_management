package com.example.pbl5.model;

import jakarta.persistence.*;

@Entity
@Table(name = "fields")
public class Field {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "field_id")
    private Integer fieldId;

    @Column(name = "field_name")
    private String fieldName;

    @Column(name = "field_type")
    private String fieldType;

    @Column(name = "price_per_hour")
    private Double pricePerHour;

    @Column(name = "status")
    private String status;

    public Field() {}

    public Integer getFieldId() {
        return fieldId;
    }

    public String getFieldName() {
        return fieldName;
    }

    public String getFieldType() {
        return fieldType;
    }

    public Double getPricePerHour() {
        return pricePerHour;
    }

    public String getStatus() {
        return status;
    }
}

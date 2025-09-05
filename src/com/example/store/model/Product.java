package com.example.store.model;

import java.util.List;

public class Product implements Cloneable {
    private String id;
    private String name;
    private List<String> attributes;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<String> attributes) {
        this.attributes = attributes;
    }

    @Override
    public Product clone() {
        try {
            Product p = (Product) super.clone();
            if (this.attributes != null) {
                p.attributes = new java.util.ArrayList<>(this.attributes);
            }

            return p;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}

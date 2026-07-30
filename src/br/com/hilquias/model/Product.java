package br.com.hilquias.model;

import java.math.BigDecimal;

public class Product {
    public String getVendor() {
        return vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private int id;
    private String name;
    private String brand;
    private String category;
    private BigDecimal price;
    private int stock;
    private String vendor;

    public String toString() {
        return ("==========================\n" +
                "ID: %d\n" +
                "Nome: %s\n" +
                "Marca: %s\n" +
                "Categoria: %s\n" +
                "Preço: %s\n" +
                "Estoque: %d\n" +
                "Fornecedor: %s\n" +
                "==========================\n").formatted(id, name, brand, category ,price, stock, vendor);
    }
}

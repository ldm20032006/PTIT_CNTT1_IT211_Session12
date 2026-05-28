package com.example.demo.jws_session12_bai3.model;

import java.util.Objects;

public class Order {

    private Long id;
    private String customerName;
    private String product;
    private Integer quantity;
    private Double totalAmount;

    public Order() {
    }

    public Order(Long id, String customerName, String product, Integer quantity, Double totalAmount) {
        this.id = id;
        this.customerName = customerName;
        this.product = product;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Order order)) {
            return false;
        }
        return Objects.equals(id, order.id)
                && Objects.equals(customerName, order.customerName)
                && Objects.equals(product, order.product)
                && Objects.equals(quantity, order.quantity)
                && Objects.equals(totalAmount, order.totalAmount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, customerName, product, quantity, totalAmount);
    }
}

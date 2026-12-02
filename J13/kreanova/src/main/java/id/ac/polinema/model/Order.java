/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.model;

import java.time.LocalDateTime;

/**
 * Satu pesanan pre-order Kreanova.
 *
 * @author jiada
 */
public class Order {

    private final String code;
    private final Customer customer;
    private final String product;
    private final String note;
    private final LocalDateTime createdAt;
    private OrderStatus status;

    public Order(String code, Customer customer, String product, String note, OrderStatus status) {
        this.code = code;
        this.customer = customer;
        this.product = product;
        this.note = note;
        this.status = status;
        this.createdAt = LocalDateTime.now();
    }

    public String getCode() {
        return code;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getProduct() {
        return product;
    }

    public String getNote() {
        return note;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return code + " - " + customer.getName() + " - " + product + " - " + status.getLabel();
    }
}
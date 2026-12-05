/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.service;

import id.ac.polinema.model.Customer;
import id.ac.polinema.model.Order;
import id.ac.polinema.model.OrderStatus;
import id.ac.polinema.repository.OrderRepository;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collection;

/**
 *
 * @author jiada
 */
public class OrderService {

    private static final DateTimeFormatter CODE_DATE = DateTimeFormatter.ofPattern("yyyyMMdd");
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order createOrder(String name, String phone, String product, String note) {
        Customer customer = new Customer(name, phone);
        Order order = new Order(nextCode(), customer, product, note, OrderStatus.MENUNGGU_KONFIRMASI);
        repository.save(order);
        return order;
    }

    public Collection<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order findOrder(String code) {
        return repository.findByCode(code);
    }

    public int count() {
        return repository.findAll().size();
    }

    private String nextCode() {
        String date = LocalDate.now().format(CODE_DATE);
        int sequence = count() + 1;
        String code;
        do {
            code = "KRN-" + date + "-" + String.format("%03d", sequence);
            sequence++;
        } while (repository.findByCode(code) != null);
        return code;
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.repository;

import id.ac.polinema.model.Order;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Penyimpanan sementara di memori, cukup untuk prototipe layar Swing.
 *
 * @author jiada
 */
public class InMemoryOrderRepository implements OrderRepository {

    private final Map<String, Order> orders = new LinkedHashMap<>();

    @Override
    public void save(Order order) {
        orders.put(order.getCode(), order);
    }

    @Override
    public Order findByCode(String code) {
        return orders.get(code);
    }

    @Override
    public Collection<Order> findAll() {
        return orders.values();
    }
}
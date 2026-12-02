/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.repository;

import id.ac.polinema.model.Order;
import java.util.Collection;

/**
 * Abstraksi penyimpanan pesanan. Implementasinya bisa diganti (in-memory,
 * database, atau API) tanpa mengubah lapisan tampilan.
 *
 * @author jiada
 */
public interface OrderRepository {

    void save(Order order);

    Order findByCode(String code);

    Collection<Order> findAll();
}
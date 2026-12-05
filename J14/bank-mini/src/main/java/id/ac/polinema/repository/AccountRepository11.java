/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.repository;

/**
 *
 * @author jiada
 */
import id.ac.polinema.model.Account11;
import java.util.Collection;

public interface AccountRepository11 {

    void save(Account11 account);

    Account11 findByNumber(String accountNumber);

    Collection<Account11> findAll();
}
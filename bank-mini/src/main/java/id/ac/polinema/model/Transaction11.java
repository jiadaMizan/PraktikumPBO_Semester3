/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.model;

/**
 *
 * @author jiada
 */
public class Transaction11 {
    private TransactionType11 type;
    private double amount;

    public Transaction11(TransactionType11 type, double amount) {
        this.type = type;
        this.amount = amount;
    }

    public TransactionType11 getType() {
        return type;
    }

    public double getAmount(){
        return amount;
    }

    @Override 
    public String toString(){
        return type + " " + amount;
    }
}

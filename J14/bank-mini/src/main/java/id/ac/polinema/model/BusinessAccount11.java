/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.model;

/**
 *
 * @author jiada
 */
public class BusinessAccount11 extends Account11 {
    private static final double MINIMUM_BALANCE = 1000000;

    public BusinessAccount11 (String accountName, Customer11 owner, double balance){
        super (accountName, owner, balance);
    }

    @Override 
    protected boolean canWithdraw (double amount) {
        return amount > 0 && (getBalance() - amount >= MINIMUM_BALANCE);
    }

    @Override
    public double monthlyFee() {
        return 0;
    }

    @Override 
    public void printInfo(){
        super.printInfo();
        System.out.println("Account type: Business" );
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.model;

/**
 *
 * @author jiada
 */
public class CheckingAccount11 extends Account11 implements Auditable11{
    private double overdraftLimit;
    private static final double MONTHLY_FEE = 15000;

    public CheckingAccount11 (String accountNumber, Customer11 owner, double balance, double overdraftLimit){
        super (accountNumber, owner, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit(){
        return overdraftLimit;
    }

    @Override 
    protected boolean canWithdraw(double amount) {
        return amount > 0 && amount <= getBalance() + overdraftLimit;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Account type: Checking, overdraft limit: " + overdraftLimit);
    }

    @Override 
    public double monthlyFee() {
        return MONTHLY_FEE;
    }

    @Override 
    public String auditLog(){
        return "Audit Log | No Rekening: " + getAccountNumber() + " | Saldo: " + getBalance();
    }
}

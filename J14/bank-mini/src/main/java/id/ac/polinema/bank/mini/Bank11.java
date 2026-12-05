/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.bank.mini;

import id.ac.polinema.repository.*;
import id.ac.polinema.model.*;
import java.util.Collection;

/**
 *
 * @author jiada
 */
public class Bank11 {
    private AccountRepository11 repository;

    public Bank11 (AccountRepository11 repository){
        this.repository = repository;
    }

    public boolean addAccount(Account11 account){
        if (repository.findByNumber(account.getAccountNumber()) != null){
            return false;
        }
        repository.save(account);
        return true;
    }

    public Account11 findAccount(String accountNumber) {
        return repository.findByNumber(accountNumber);
    }

    public Collection<Account11> getAllAccounts() {
        return repository.findAll();
    }

    public String nextAccountNumber() {
        int highest = 0;
        for (Account11 account : repository.findAll()) {
            String number = account.getAccountNumber();
            if (number != null && number.matches("A\\d+")) {
                highest = Math.max(highest, Integer.parseInt(number.substring(1)));
            }
        }
        return String.format("A%03d", highest + 1);
    }
    
    public void printAllAccounts() {
        for (Account11 acc : repository.findAll()) {
            acc.printInfo();
        }
    } 

    public void printMonthlyFees() {
        for (Account11 acc : repository.findAll()) {
            System.out.println(acc.getAccountNumber() + " fee: " + acc.monthlyFee());
        }
    }

    public void processMonthEnd() {
        for(Account11 acc : repository.findAll()) {
            if (acc instanceof InterestBearing11 bearing) {
                bearing.applyInterest();
                System.out.println(acc.getAccountNumber() + " interest applied, new balanced: " + acc.getBalance());
            }
            System.out.println(acc.getAccountNumber() + " monthly fee: " + acc.monthlyFee());
        }
    }

    public void printAuditLog() {
        for (Account11 acc : repository.findAll()) {
            if (acc instanceof Auditable11 audit) {
                System.out.println(audit.auditLog()); 
            }
        }
    }

    public void printHistory(String accountNumber){
        Account11 acc = findAccount(accountNumber);
        if (acc == null){
            System.out.println("Account not found: " + accountNumber);
            return;
        }
        for (Transaction11 t : acc.getHistory()) {
            System.out.println(accountNumber + "" + t);
        }
    }
}

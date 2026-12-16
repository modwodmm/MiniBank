package com.modwodmm.minibank;

import java.math.BigDecimal;

public class Account{
    private String username;
    private String pin;
    private BigDecimal balance;

    //Constructor
    public Account(String username, String pin, BigDecimal balance){
        this.username = username;
        this.pin = pin;
        this.balance = balance;
    }

    public Account(){}

    //Verifies pin
    public boolean checkPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    //Shows balance
    public BigDecimal getBalance(){
        return balance;
    }

    //Deposits money
    public boolean deposit(BigDecimal depositAmount) {
        if(depositAmount.signum() <= 0) {
            return false;
        }
        balance = balance.add(depositAmount);
        return true;
    }

    //Withdraws money
    public boolean withdraw(BigDecimal withdrawalAmount) {
        if(withdrawalAmount.compareTo(balance) > 0 || withdrawalAmount.signum() <= 0) {
            return false;
        }
        balance = balance.subtract(withdrawalAmount);
        return true;
    }

    //Username getter
    public String getUsername() {
        return this.username;
    }

    //Pin getter
    public String getPin() {
        return this.pin;
    }

}
package com.modwodmm.minibank;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts = new ArrayList<>();
    private DataManager dataManager;
    private Account currentAccount;

    public Bank(DataManager dataManager){
        this.dataManager = dataManager;
        loadAccounts();
    }

    public void loadAccounts(){
        accounts = dataManager.load();
    }

    public boolean existingAccounts(){
        return !accounts.isEmpty();
    }

    public int login(String username, String pin){
        if(username == null || username.isBlank()){
            return 1;
        }
        if(pin == null || pin.isBlank()){
            return 2;
        }
        for(Account account : accounts){
            if(account.getUsername().equals(username)){
                if(account.checkPin(pin)){
                    currentAccount = account;
                    return 0;
                }
                return 4;
            }
        }
        return 3;
    }

    public int createAccount(String username, String pin, BigDecimal balance){
        if(username == null ||username.isBlank()){
            return 1;
        }
        for(Account account : accounts){
            if(account.getUsername().equals(username)){
                return 2;
            }
        }
        if(pin == null || pin.isBlank()){
            return 3;
        }
        if(balance.signum() <= 0){
            return 4;
        }
        Account account = new Account(username, pin, balance);
        accounts.add(account);
        dataManager.save(accounts);
        login(username, pin);
        return 0;
    }

    public boolean isLoggedIn(){
        return currentAccount != null;
    }

    public void logout(){
        currentAccount = null;
    }

    public int withdraw(BigDecimal amount){
        if(currentAccount != null){
            boolean success =  currentAccount.withdraw(amount);
            if(success){
                dataManager.save(accounts);
                return 0;
            }
            return 1;
        }
        return 2;
    }

    public int deposit(BigDecimal amount){
        if(currentAccount != null){
            boolean success = currentAccount.deposit(amount);
            if(success){
                dataManager.save(accounts);
                return 0;
            }
            return 1;
        }
        return 2;
    }

    public List<AccountDetails> getAccounts(){
        List<AccountDetails> accountDetailsList = new ArrayList<>();
        for(Account account : accounts){
            AccountDetails accountDetails = new AccountDetails(account.getUsername(), account.getBalance());
            accountDetailsList.add(accountDetails);
        }
        return accountDetailsList;
    }

    public BigDecimal getBalance(){
        return currentAccount.getBalance();
    }

}

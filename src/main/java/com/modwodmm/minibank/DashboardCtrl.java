package com.modwodmm.minibank;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.io.IOException;

public class DashboardCtrl {

    private Bank bank;
    private SceneManager manager;
    @FXML
    private Button withdrawButton;
    @FXML
    private Button depositButton;
    @FXML
    private Button logoutButton;
    @FXML
    private Button showAccountsButton;
    @FXML
    private Label balanceLabel;

    public DashboardCtrl(Bank bank, SceneManager manager){
        this.bank = bank;
        this.manager = manager;
    }

    @FXML
    public void initialize(){
        balanceLabel.setText(CurrencyFormatter.formatter(bank.getBalance()));
    }

    @FXML
    private void withdraw() throws IOException {
        manager.switchToWithdraw();
    }

    @FXML
    private void deposit() throws IOException{
        manager.switchToDeposit();
    }

    @FXML
    private void showAccounts() throws IOException{
        manager.switchToShowAccount();
    }

    @FXML
    private void logout() throws IOException{
        bank.logout();
        manager.switchToMenu();
    }

}

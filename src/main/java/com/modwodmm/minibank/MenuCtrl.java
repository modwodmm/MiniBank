package com.modwodmm.minibank;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.io.IOException;

public class MenuCtrl {

    @FXML
    private Button accountButton;
    @FXML
    private Button loginButton;
    private Bank bank;
    private SceneManager manager;

    public MenuCtrl(Bank bank, SceneManager manager){
        this.bank = bank;
        this.manager = manager;
    }

    public void initialize(){
        updateLoginButton();
    }

    private void updateLoginButton(){
        if(!bank.existingAccounts()){
            loginButton.setDisable(true);
        }
    }

    @FXML
    private void createAccount() throws IOException {
        manager.switchToAccount();
    }
    @FXML
    private void login() throws IOException{
        manager.switchToLogin();
    }

}

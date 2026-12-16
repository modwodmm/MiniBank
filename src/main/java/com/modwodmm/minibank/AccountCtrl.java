package com.modwodmm.minibank;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.math.BigDecimal;

public class AccountCtrl {

    private Bank bank;
    private SceneManager manager;
    @FXML
    private Button returnButton;
    @FXML
    private Button enterButton;
    @FXML
    private TextField userText;
    @FXML
    private PasswordField passText;
    @FXML
    private TextField balText;
    @FXML
    private Label errorLabel;

    public AccountCtrl(Bank bank, SceneManager manager){
        this.bank = bank;
        this.manager = manager;
    }

    @FXML
    private void returnToMenu() throws IOException {
        manager.switchToMenu();
    }

    @FXML
    private void newAccount() throws IOException{
        BigDecimal amount = null;
        if(balText.getText() == null || balText.getText().isBlank()){
            errorLabel.setText("Please enter a balance!");
            return;
        }
        try{
            amount = new BigDecimal(balText.getText());
        } catch (NumberFormatException e) {
            errorLabel.setText("Please enter a number as balance!");
            return;
        }
        switch(bank.createAccount(userText.getText(), passText.getText(), amount)){
            case 1:
                errorLabel.setText("Please enter a username!");
                break;
            case 2:
                errorLabel.setText("Username is already taken");
                break;
            case 3:
                errorLabel.setText("Please enter a password!");
                break;
            case 4:
                errorLabel.setText("This amount cannot be your balance!");
                break;
            case 0:
                manager.switchToMenu();
                break;
        }
    }

}

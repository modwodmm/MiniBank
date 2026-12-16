package com.modwodmm.minibank;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class LoginCtrl {

    private Bank bank;
    private SceneManager manager;
    @FXML
    private TextField userText;
    @FXML
    private PasswordField passText;
    @FXML
    private Button enterButton;
    @FXML
    private Button returnButton;
    @FXML
    private Label errorLabel;

    public LoginCtrl(Bank bank, SceneManager manager){
        this.bank = bank;
        this.manager = manager;
    }

    @FXML
    private void returnToMenu() throws IOException {
        manager.switchToMenu();
    }

    @FXML
    private void login() throws IOException{
        switch(bank.login(userText.getText(), passText.getText())){
            case 1:
                errorLabel.setText("Enter a username!");
                break;
            case 2:
                errorLabel.setText("Enter the password!");
                break;
            case 3:
                errorLabel.setText("No such account exists");
                break;
            case 4:
                errorLabel.setText("The password is incorrect");
                break;
            case 0:
                manager.switchToDashboard();
                break;
        }
    }

}

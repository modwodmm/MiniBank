package com.modwodmm.minibank;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.math.BigDecimal;

public class WithdrawCtrl {

    private Bank bank;
    private SceneManager manager;
    @FXML
    private TextField amountText;
    @FXML
    private Button enterButton;
    @FXML
    private Button returnButton;
    @FXML
    private Label balanceLabel;
    @FXML
    private Label errorLabel;

    public WithdrawCtrl(Bank bank, SceneManager manager){
        this.bank = bank;
        this.manager = manager;
    }

    @FXML
    public void initialize(){
        balanceLabel.setText(CurrencyFormatter.formatter(bank.getBalance()));
    }

    @FXML
    private void withdraw() throws IOException {
        BigDecimal amount = null;
        if(amountText.getText().isBlank()){
            errorLabel.setText("Please enter an amount!");
            return;
        }
        try{
            amount = new BigDecimal(amountText.getText());
        }
        catch(NumberFormatException e){
            errorLabel.setText("Please enter a number!");
            return;
        }
        switch(bank.withdraw(amount)){
            case 1:
                errorLabel.setText("Invalid Amount!");
                break;
            case 2:
                errorLabel.setText("You are not logged in!");
                break;
            case 0:
                manager.switchToDashboard();
                break;
        }
    }

    @FXML
    private void returnToDashboard() throws IOException{
        manager.switchToDashboard();
    }

}

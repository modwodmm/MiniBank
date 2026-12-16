package com.modwodmm.minibank;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.IOException;
import java.math.BigDecimal;

public class ShowAccountsCtrl {

    private Bank bank;
    private SceneManager manager;
    @FXML
    private TableView<AccountDetails> accountTable;
    @FXML
    private TableColumn<AccountDetails, String> userColumn;
    @FXML
    private TableColumn<AccountDetails, BigDecimal> balanceColumn;
    @FXML
    private Button returnButton;

    public ShowAccountsCtrl(Bank bank, SceneManager manager){
        this.bank = bank;
        this.manager = manager;
    }

    @FXML
    public void initialize(){
        userColumn.setCellValueFactory(
                cell -> new SimpleStringProperty(cell.getValue().username())
        );
        balanceColumn.setCellValueFactory(
                cell -> new SimpleObjectProperty<>(cell.getValue().balance())
        );
        accountTable.getItems().setAll(bank.getAccounts());
    }

    @FXML
    private void returnToDashboard() throws IOException {
        manager.switchToDashboard();
    }

}

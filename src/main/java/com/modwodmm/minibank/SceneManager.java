package com.modwodmm.minibank;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneManager{

    private Bank bank;
    private Stage stage;

    public SceneManager(Bank bank, Stage stage){
        this.bank = bank;
        this.stage = stage;
    }

    public void switchToMenu() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("menu.fxml"));
        loader.setControllerFactory(type -> {
            if(type == MenuCtrl.class){
                return new MenuCtrl(bank, this);
            }
            try{
                return type.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }
    public void switchToAccount() throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("account.fxml"));
        loader.setControllerFactory(type -> {
            if(type == AccountCtrl.class){
                return new AccountCtrl(bank, this);
            }
            try{
                return type.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }
    public void switchToLogin() throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("login.fxml"));
        loader.setControllerFactory(type -> {
            if(type == LoginCtrl.class){
                return new LoginCtrl(bank, this);
            }
            try{
                return type.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }
    public void switchToDashboard() throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dashboard.fxml"));
        loader.setControllerFactory(type -> {
            if(type == DashboardCtrl.class){
                return new DashboardCtrl(bank, this);
            }
            try{
                return type.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }
    public void switchToWithdraw() throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("withdraw.fxml"));
        loader.setControllerFactory(type -> {
            if(type == WithdrawCtrl.class){
                return new WithdrawCtrl(bank, this);
            }
            try{
                return type.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }
    public void switchToDeposit() throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("deposit.fxml"));
        loader.setControllerFactory(type -> {
            if(type == DepositCtrl.class){
                return new DepositCtrl(bank, this);
            }
            try{
                return type.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }
    public void switchToShowAccount() throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("showAccounts.fxml"));
        loader.setControllerFactory(type -> {
            if(type == ShowAccountsCtrl.class){
                return new ShowAccountsCtrl(bank, this);
            }
            try{
                return type.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }

}

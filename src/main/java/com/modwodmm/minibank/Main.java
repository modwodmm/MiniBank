package com.modwodmm.minibank;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class Main extends Application{

    private DataManager dataManager = new DataManager();
    private Bank bank = new Bank(dataManager);
    private SceneManager sceneManager;

    public static void main(String[] args){
        launch(args);
    }
    @Override
    public void start(Stage stage) throws IOException {
        sceneManager = new SceneManager(bank, stage);
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("menu.fxml")
        );
        loader.setControllerFactory(type -> {
            if(type == MenuCtrl.class){
                return new MenuCtrl(bank, sceneManager);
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
        stage.setResizable(false);
        stage.getIcons().add(new Image(
                Objects.requireNonNull(
                        getClass().getResourceAsStream("/com/modwodmm/minibank/images/MiniBank_logo.png")
                )));
        stage.setTitle("MiniBank");
        stage.show();
    }

}

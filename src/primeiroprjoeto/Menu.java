/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML.java to edit this template
 */
package primeiroprjoeto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

/**
 *
 * @author William
 */
public class Menu extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {
        
        try{
        
        Parent root = FXMLLoader.load(getClass().getResource("FXMLMenu.fxml"));
        stage.setTitle("Jogo do Tabuleiro");
        Image icon = new Image("feliz.png");
        stage.getIcons().add(icon);
        Scene scene = new Scene(root,1060,770);
        
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package primeiroprjoeto;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventType;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;
import primeiroprjoeto.Jogador.Jogador;

/**
 * FXML Controller class
 *
 * @author William
 */
public class FXMLVitoriaController implements Initializable {

    
    private ArrayList<Jogador> resultado = new ArrayList();
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    
    @FXML
    private ImageView imgVencedor;

    @FXML
    private Label nomeVencedor;

    @FXML
    private ListView<String> listaJogadores;
   
    @FXML
    private Label jogadas;

    @FXML
    private Label casaVencedor;
    
    @FXML
    private Label vencedorTipo;
    
    @FXML
    private Button recomecar;
    
    
    public void carregarJogadores(Jogador jogador){
        resultado.add(jogador);
    }
    
    public void animar(){
        RotateTransition rotate = new RotateTransition();
        rotate.setNode(imgVencedor);
        rotate.setDuration(Duration.millis(1000));
        rotate.setCycleCount(TranslateTransition.INDEFINITE);
        rotate.setInterpolator(Interpolator.LINEAR);
        rotate.setByAngle(360);
        rotate.setAxis(Rotate.Y_AXIS);
        rotate.play();
        
    }
    
    public void preencherLista(){
        //lembrar de excluir o ganhador da lista
        ObservableList<String> items = FXCollections.observableArrayList();
        for(Jogador j : resultado){
           items.add(j.getNome()+"  |   "+j.getTipo()+ "  |   Jogadas: "+j.getJogadas()+"  |   Casa: "+ j.getCasaAtual());
        }
        listaJogadores.setItems(items);
        
        
    }
    public void preencherVencedor(String nome, String emoji,String casaAtual, String rodadas, String tipo){
        Image imagem = new Image(emoji+".png");
        
        nomeVencedor.setText(nome);
        
        imgVencedor.setImage(imagem);
        
        jogadas.setText("Jogadas: "+rodadas);
        
        casaVencedor.setText("Casa: "+casaAtual);
        
        vencedorTipo.setText(tipo);
    }
    
    @FXML
    public void reiniciar(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("FXMLMenu.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}

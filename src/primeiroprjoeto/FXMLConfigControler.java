/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primeiroprjoeto;


import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Random;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import primeiroprjoeto.Jogador.Jogador;
import primeiroprjoeto.Jogador.JogadorAzarado;
import primeiroprjoeto.Jogador.JogadorComum;
import primeiroprjoeto.Jogador.JogadorSorte;

/**
 *
 * @author William
 */
public class FXMLConfigControler implements Initializable {
    
    
    @FXML
    private Text textoQuatn;

    @FXML
    private ComboBox<String> adicionarJogador;

    @FXML
    private Button iniciar;
    
    @FXML
    private ListView<String> listaJogadores;
    
    @FXML
    private Button adicionar;
    
    
    private int quantJogadores = 0;
    private int contador = 0;
    private String categoria = "none";
    private String categoriaAtual;
    
    private ArrayList<Jogador> selecionados = new ArrayList();
    
    private ObservableList<Jogador> obsJogador;
    
    @FXML
    public void addJogador(ActionEvent event){
        
        if(quantJogadores == 5 && categoriaAtual.equals(adicionarJogador.getValue())){
           
            for(int i = 0; i < 5;i++){
                if(!selecionados.get(i).getTipo().equals(categoriaAtual)){
                    break;
                }
                if(i == 4){
                 if(selecionados.get(i).getTipo().equals(categoriaAtual)){
                     textoQuatn.setText("Escolha outro tipo de jogador.");
                     return;
                    }  
                }
            }
           
        }
        
        if(quantJogadores == 6){
            return;
        }   
        
        Random random = new Random();
        
        String[] icones = {
            "chines","confiante", "feliz","triste","frio","positivo","nao","raiva","haha","tantoFaz"
        };
        
        int num = random.nextInt(icones.length);
        
        String escolhido = adicionarJogador.getValue();
            if (escolhido != null) {
                
                quantJogadores++;
    
             Jogador novoJogador = null;
             
             if(escolhido.equals("Jogador Comum")){
                 novoJogador = new JogadorComum("Jogador " + (quantJogadores), icones[num]);
             }else if(escolhido.equals("Jogador Azarado")){
                 novoJogador = new JogadorAzarado("Jogador " + (quantJogadores), icones[num]);
             }else if(escolhido.equals("Jogador Sortudo")){
                 novoJogador = new JogadorSorte("Jogador " + (quantJogadores), icones[num]);
             }
 
                textoQuatn.setText("Número de jogadores: " + quantJogadores + "/6");
                selecionados.add(novoJogador);
                atualizarListView();
                
                categoriaAtual = escolhido;
                if(!categoria.equals(categoriaAtual) && categoriaAtual != null){
                    categoria = categoriaAtual;
                    contador++;
                    if(contador >= 2){
                        iniciar.setOpacity(1.0);
                        iniciar.setDisable(false);
                    }
                }      
                
                if(quantJogadores == 6){
                    adicionarJogador.setOpacity(0);
                    adicionarJogador.setDisable(true);
                    
                    adicionar.setOpacity(0);
                    adicionar.setDisable(true);
                    
                }
                
            }
    }
    
     private void atualizarListView() {
        ObservableList<String> items = FXCollections.observableArrayList();
        for (Jogador jogador : selecionados) {
            items.add(jogador.getNome()+"  |  Emoji: "+jogador.getEmoji()+"  |  Tipo: "+ jogador.getTipo());
        }
        listaJogadores.setItems(items);
    }
     
     
    
    
    @Override
    public void initialize(URL url, ResourceBundle bd) {
        
        String[] tipos = { "Jogador Comum", "Jogador Sortudo", "Jogador Azarado"};
        adicionarJogador.getItems().addAll(tipos);
  
    }
    
    @FXML
    private void jogar(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("FXMLJogo.fxml"));
        Parent root = loader.load();
        
        FXMLJogoController jogo = loader.getController();
        
        
    if (jogo == null) {
        System.err.println("FXMLJogoController is null");
        return;
    }

    // Passa a lista de jogadores para o novo controlador
    if (selecionados != null && !selecionados.isEmpty()) {
        jogo.carregarJogadores(selecionados);
    } else {
        System.err.println("Nenhum jogador foi selecionado ou a lista de jogadores está nula.");
    }
        
       
       jogo.inserirJogadores();
       jogo.definirPrimeiro();
        
        Scene scene = new Scene(root);
        Stage stage = (Stage) iniciar.getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }


    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package primeiroprjoeto;

//import java.awt.Color;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Random;
import java.util.ResourceBundle;
import javafx.animation.Interpolator;
import javafx.animation.PauseTransition;
import javafx.animation.RotateTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Shape;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;
import primeiroprjoeto.Jogador.Jogador;
import primeiroprjoeto.Jogador.JogadorAzarado;
import primeiroprjoeto.Jogador.JogadorComum;
import primeiroprjoeto.Jogador.JogadorSorte;


/**
 * FXML Controller class
 *
 * @author William
 */
public class FXMLJogoController implements Initializable {

    private boolean repetir = false;
    private boolean mesmoTipo = false;
    private int vezDe =0;
    private String escolhido;
    private ArrayList<Jogador> lista = new ArrayList();
    private ArrayList<String> naoJoga = new ArrayList();
    private ArrayList<String> nomes = new ArrayList<>();
    
    
    @FXML
    private Pane pane;

    @FXML
    private Label nomeJogador;
    
    @FXML
    private Label tipo;
    
    @FXML
    private Button play;

    @FXML
    private Label jogar;

    @FXML
    private Label total;

    @FXML
    private Label avisos;
    
    @FXML
    private ImageView dado1;

    @FXML
    private ImageView dado2;

    @FXML
    private Circle ponto0;

    @FXML
    private ComboBox<String> listaRetorno;
    
    @FXML
    private Button escolhaButtom;
    
    @FXML
    private ImageView carta;

    @FXML
    private Button sortear;
    
    
   
    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }
    
     public void carregarJogadores(ArrayList<Jogador>jogadores){
        lista.addAll(jogadores);
        
    }
     
    public void definirPrimeiro(){
        if(lista.size() != 0){
            
            nomeJogador.setText(lista.get(0).getNome());
            
            if(lista.get(0).getTipo().equals("Jogador Comum")){
                tipo.setText("Comum");
            }else if(lista.get(0).getTipo().equals("Jogador Azarado")){
                tipo.setText("Azarado");
            }else{
                tipo.setText("Sortudo");
            }
            
            
        }
    }
    
    @FXML
    public void jogando(ActionEvent event){
    
        avisos.setText(" ");
        //verificando se nao pode jogar 
        
      if(naoJoga.size()>0){  
            for(String jogador : naoJoga){
                if(nomeJogador.getText().equals(jogador)){

                    if(vezDe + 1 < lista.size()){
                                vezDe++;
                            }else{
                                vezDe = 0;
                            }
                    nomeJogador.setText(lista.get(vezDe).getNome());
                    
                    if(lista.get(vezDe).getTipo().equals("Jogador Comum")){
                        tipo.setText("Comum");
                    }else if(lista.get(vezDe).getTipo().equals("Jogador Azarado")){
                        tipo.setText("Azarado");
                    }else{
                        tipo.setText("Sortudo");
                    }
                    
                    avisos.setText(jogador +" pulou turno!\nVez de "+ nomeJogador.getText()+".");
                    naoJoga.remove(jogador);
                    return;
                }
            }
        }
      
        
        play.setDisable(true);
        jogar.setOpacity(0);
        //sorteando os dados do jogador atual
        int casaAnterior = 0;
        int casaAtual = 0;
       
        for(Jogador jogador : lista){
            
            if(nomeJogador.getText().equals(jogador.getNome())){
                
                
                casaAnterior = jogador.getCasaAtual();
                

                
                jogador.rolarDados();                
                
                Image image1 = new Image("dado"+jogador.getDado1()+".png");
                Image image2 = new Image("dado"+jogador.getDado2()+".png");
                
                dado1.setImage(image1);
                dado2.setImage(image2);
                int totalDados = jogador.getDado1() + jogador.getDado2();
                
                jogador.setCasaAtual(totalDados + jogador.getCasaAtual() );
                jogador.setJogadas(jogador.getJogadas() + 1);
                
                casaAtual = jogador.getCasaAtual();
                
                // transformando int para string
                total.setText(String.valueOf(totalDados));
                if(jogador.getDado1() == jogador.getDado2() && jogador.getDado1() != 0){
                    repetir = true;
                }
            }
        }
        
        //-----mover jogador-----------------
        
        int distancia = casaAtual - casaAnterior;
        double duracao = 500/distancia;
        double duracao2 = 500/distancia;
        
        SequentialTransition sequencial = new SequentialTransition();

          for(int i = casaAnterior; i < casaAtual;i++ ){
              
            if(i + 1 > 40 ){
                  break;
              }

                PauseTransition pause = new PauseTransition(Duration.millis(duracao));


                TranslateTransition translate = new TranslateTransition();
                translate.setDuration(Duration.millis(duracao));

                for(Node node: pane.getChildren()){
                    if(node instanceof ImageView){
                        if(node.getId().equals(nomeJogador.getText())){
                            translate.setNode(node);
                                }
                            }
                    }


                      double antigoX = 0;
                      double antigoY = 0;
                      double proximoX = 0;
                      double proximoY = 0;

                    for(Node node : pane.getChildren()){
                        if(node instanceof Circle){

                            if(node.getId().equals((String.valueOf(i)))){
                                antigoX = ((Circle) node).getLayoutX();
                                antigoY = ((Circle) node).getLayoutY();
                            }

                            if(node.getId().equals((String.valueOf( i + 1)))){
                                proximoX = ((Circle) node).getLayoutX() - antigoX;
                                proximoY = ((Circle) node).getLayoutY() - antigoY;
                            }
                        }
                    }  
                    translate.setByX(proximoX);
                    translate.setByY(proximoY);

                    sequencial.getChildren().addAll(pause,translate);
                    duracao +=500/distancia;
                    System.out.println("duracao = "+ duracao);
            }
          
           SequentialTransition sequencial2 = new SequentialTransition();

            for(int i = casaAnterior; i < casaAtual;i++ ){

                if(i + 1 > 40 ){
                    break;
                }

              PauseTransition pause = new PauseTransition(Duration.millis(duracao2));


              TranslateTransition translate = new TranslateTransition();
              translate.setDuration(Duration.millis(duracao2));


               for(Node node: pane.getChildren()){
                  if(node instanceof Text){
                      if(node.getId().equals(nomeJogador.getText())){
                          translate.setNode(node);
                              }
                          }
                  }


                    double antigoX = 0;
                    double antigoY = 0;
                    double proximoX = 0;
                    double proximoY = 0;

                  for(Node node : pane.getChildren()){
                      if(node instanceof Circle){

                          if(node.getId().equals((String.valueOf(i)))){
                              antigoX = ((Circle) node).getLayoutX();
                              antigoY = ((Circle) node).getLayoutY();
                          }

                          if(node.getId().equals((String.valueOf( i + 1)))){
                              proximoX = ((Circle) node).getLayoutX() - antigoX;
                              proximoY = ((Circle) node).getLayoutY() - antigoY;
                          }
                      }
                  }  
                  translate.setByX(proximoX);
                  translate.setByY(proximoY);

                  sequencial2.getChildren().addAll(pause,translate);
                  duracao2 += 500/distancia;
            }
    
          sequencial.play();
          sequencial2.play();
          sequencial2.setOnFinished(e -> {
 //------------------------------fim da movimentacao----------------------------------             
             // passando o turno ou repetindo 
            
           
             
           Image dadoZero = new Image("dado0.png");          
                
            dado1.setImage(dadoZero);
            dado2.setImage(dadoZero);
            total.setText("0");
            
            play.setDisable(false);
            jogar.setOpacity(1);
          for(Jogador jogador : lista){
             
              boolean naoJ = false;
              
           if(jogador.getNome().equals(nomeJogador.getText())){
               
               
               
               
                if(jogador.getDado1() != 0 && jogador.getDado2() != 0){
                  
                    jogador.setDado1(0);
                    jogador.setDado2(0);
                    
                    
                    int cAtual = jogador.getCasaAtual();
               
                    if(jogador.getCasaAtual() >= 40){
                        // transferir para a tela de vitoria
                        transferirVitoria();
                        return;
                    }else if(cAtual == 10 || cAtual == 25 || cAtual == 38){
                        naoJoga.add(jogador.getNome());
                        avisos.setText(jogador.getNome()+" nao jogara no\nproximo turno!");
                        naoJ = true;
                    } else if(cAtual == 5 || cAtual == 15 || cAtual == 30){

                         play.setDisable(true);
                         jogar.setOpacity(0);
                         moverVerde(cAtual,cAtual + 3, jogador.getNome());
                         return;
                     }else if(cAtual == 17 || cAtual == 27){
                        
                           for(Jogador j: lista){
                                if(!j.getNome().equals(nomeJogador.getText())){
                                    nomes.add(j.getNome());
                                }
                            }

                            if(nomes.size() > 0){
                               listaRetorno.getItems().addAll(nomes);
                               listaRetorno.setOpacity(1);
                               listaRetorno.setDisable(false);
                               escolhaButtom.setDisable(false);
                               escolhaButtom.setOpacity(1);
                               avisos.setText("Escolha um jogador para\nvoltar ao inicio.");
                            }
                              play.setDisable(true);
                              jogar.setOpacity(0);
    
                            return;
                    } else if(cAtual == 20 || cAtual == 35){
                        trocarPosicao(cAtual, jogador.getNome());
                        return;
                    }else if (cAtual == 13 ){
                        
                        carta.setOpacity(1);
                        sortear.setDisable(false);
                        return;
                        
                    }
                    
                    
     
                    if(!repetir){
                        if(vezDe + 1 < lista.size()){
                            vezDe++;
                        }else{
                         vezDe = 0;
                        }
                        
                        //passando o turno pro proximo jogador;
                        nomeJogador.setText(lista.get(vezDe).getNome());
                        
                        if(lista.get(vezDe).getTipo().equals("Jogador Comum")){
                        tipo.setText("Comum");
                        }else if(lista.get(vezDe).getTipo().equals("Jogador Azarado")){
                            tipo.setText("Azarado");
                        }else{
                            tipo.setText("Sortudo");
                        }
                        
                      }else{
                          if(naoJ){
                                    avisos.setText(jogador.getNome()+" repete a vez\nporem nao jogara pois\npulou turno!");
                          }else{
                                    avisos.setText(jogador.getNome()+" repete a vez.");
                           }
                           repetir = false;
                    }
                }
            }
          
       }
          });
    }
    
    
    @FXML
    public void retornarJogador(ActionEvent event){
        
     escolhido = listaRetorno.getValue();
     
     if(escolhido == null){
         return;
     }
        
        
        listaRetorno.setOpacity(0);
        listaRetorno.setDisable(true); 
        escolhaButtom.setDisable(true);
        escolhaButtom.setOpacity(0);

        
        int cAtual = 0;
        for(Jogador j : lista){
            if(j.getNome().equals(escolhido)){
                cAtual = j.getCasaAtual();
                j.setCasaAtual(0);
                break;
            }
        }
        
        double antigoX = 0;
        double antigoY = 0;
        
        TranslateTransition translate1 = new TranslateTransition();
        translate1.setDuration(Duration.millis(500));
        
          for(Node node : pane.getChildren()){
            if(node instanceof ImageView){
                if(node.getId().equals(escolhido)){
                    translate1.setNode(node);
                }
            }
        }
          
        TranslateTransition translate2 = new TranslateTransition();
        translate1.setDuration(Duration.millis(500));
        
          for(Node node : pane.getChildren()){
            if(node instanceof Text){
                if(node.getId().equals(escolhido)){
                    translate2.setNode(node);
                }
            }
        }
          
          for(Node node : pane.getChildren()){
            if(node instanceof Circle){
                if(node.getId().equals(String.valueOf(cAtual))){
                    antigoX = node.getLayoutX();
                    antigoY = node.getLayoutY();
                }
            }
        }
          translate1.setByX(ponto0.getLayoutX() - antigoX);
          translate1.setByY(ponto0.getLayoutY() - antigoY);
          
          translate2.setByX(ponto0.getLayoutX() - antigoX);
          translate2.setByY(ponto0.getLayoutY() - antigoY);
          
        translate1.play();
        translate2.play();
        translate2.setOnFinished(e ->{
                        
                        play.setDisable(false);
                        jogar.setOpacity(1);
                
                        listaRetorno.getItems().clear();
                        nomes.clear();
            
                      if(!repetir){
                        if(vezDe + 1 < lista.size()){
                            vezDe++;
                        }else{
                         vezDe = 0;
                        }
                        avisos.setText(" ");
                        
                        //passando o turno pro proximo jogador;
                        nomeJogador.setText(lista.get(vezDe).getNome());
                        
                        if(lista.get(vezDe).getTipo().equals("Jogador Comum")){
                            tipo.setText("Comum");
                        }else if(lista.get(vezDe).getTipo().equals("Jogador Azarado")){
                            tipo.setText("Azarado");
                        }else{
                            tipo.setText("Sortudo");
                        }
                        
                      }else{
                                avisos.setText(nomeJogador.getText()+" repete a vez.");
                           }
                           repetir = false;
                       
            
        });
        
    }
    
    @FXML
    public void trocarTipo(ActionEvent event){
        
        carta.toFront();
        sortear.toFront();
        
        sortear.setDisable(true);
        int indice = 0;
        String segundaImg;
        String tipo1 = "none";
        
        String emoji = "none";
        int cAtual = 0 ;
        int jogadas = 0;
        
        Image imagem1 = new Image("cartaVerso.png");
        Image imagem3 = new Image("pacote.png");
        
        Random random = new Random();
        int numero = random.nextInt(3) + 1;
        
        if(numero == 1){
            segundaImg = "cartaComum.png";
        }else if(numero == 2){
            segundaImg = "cartaSorte.png";
        }else{
            segundaImg = "cartaAzar.png";
        }
        Image imagem2 = new Image(segundaImg);
        
        // pegando o indice do jogador
        for(Jogador j : lista){
            if(j.getNome().equals(nomeJogador.getText())){
                tipo1 = j.getTipo();
                emoji = j.getEmoji();
                cAtual = j.getCasaAtual();
                jogadas = j.getJogadas();
                break;
            }else{
                indice ++;
            }
        }
        
        // verificando se o jogador é da mesma classe que a carta etrocando.
        
        if(numero == 1 && tipo1.equals("Jogador Comum") || numero == 2 && tipo1.equals("Jogador Sortudo") || numero == 3 && tipo1.equals("Jogador Azarado") ){
            mesmoTipo = true;
        }else if (numero == 1){
            JogadorComum novo = new JogadorComum(nomeJogador.getText(),emoji);
            novo.setCasaAtual(cAtual);
            novo.setJogadas(jogadas);
            novo.setDado1(0);
            novo.setDado2(0);
            
            lista.set(indice, novo);
            
        }else if(numero == 2){
            JogadorSorte novo = new JogadorSorte(nomeJogador.getText(),emoji);
            novo.setCasaAtual(cAtual);
            novo.setJogadas(jogadas);
            novo.setDado1(0);
            novo.setDado2(0);
            
            lista.set(indice, novo);
        }else{
            JogadorAzarado novo = new JogadorAzarado(nomeJogador.getText(),emoji);
            novo.setCasaAtual(cAtual);
            novo.setJogadas(jogadas);
            novo.setDado1(0);
            novo.setDado2(0);
            
            lista.set(indice, novo);
        }
        
     
        
        carta.setImage(imagem1);
        
        RotateTransition rotate = new RotateTransition();
        rotate.setNode(carta);
        rotate.setDuration(Duration.millis(500));
        rotate.setCycleCount(5);
        rotate.setInterpolator(Interpolator.LINEAR);
        rotate.setByAngle(360);
        rotate.setAxis(Rotate.Y_AXIS);
        rotate.play();
        PauseTransition pause = new PauseTransition(Duration.millis(1000));
        
        rotate.setOnFinished(e ->{
            carta.setImage(imagem2);
            
            pause.play();
            
        });
        pause.setOnFinished(e -> {
            carta.setOpacity(0);
            carta.setImage(imagem3);
            if(mesmoTipo){
                
                mesmoTipo = false;
                if(!repetir){
                avisos.setText(nomeJogador.getText()+" é do mesmo tipo\nque a carta, nao trocará de\ntipo.");   
                }else{
                avisos.setText(nomeJogador.getText()+" é do mesmo tipo\nque a carta, nao trocará de\ntipo mas repete o turno.");   
                }
                
            }else{
                if(!repetir){
                    if(numero == 1){
                         avisos.setText(nomeJogador.getText()+" trocou de tipo\npara Jogador Comum.");
                    }else if(numero == 2){
                         avisos.setText(nomeJogador.getText()+" trocou de tipo\npara Jogador Sortudo.");
                    }else{
                        avisos.setText(nomeJogador.getText()+" trocou de tipo\npara Jogador Azarado.");
                      }
                }else{
                    if(numero == 1){
                         avisos.setText(nomeJogador.getText()+" trocou de tipo\npara Jogador Comum e\nrepete o turno.");
                    }else if(numero == 2){
                         avisos.setText(nomeJogador.getText()+" trocou de tipo\npara Jogador Sortudo e\nrepete o turno.");
                    }else{
                        avisos.setText(nomeJogador.getText()+" trocou de tipo\npara Jogador Azarado e\nrepete o turno.");
                      } 
                }

            }
            
                     if(!repetir){
                        if(vezDe + 1 < lista.size()){
                            vezDe++;
                        }else{
                         vezDe = 0;
                        }
                        
                        //passando o turno pro proximo jogador;
                        nomeJogador.setText(lista.get(vezDe).getNome());
                        
                        if(lista.get(vezDe).getTipo().equals("Jogador Comum")){
                            tipo.setText("Comum");
                        }else if(lista.get(vezDe).getTipo().equals("Jogador Azarado")){
                            tipo.setText("Azarado");
                        }else{
                            tipo.setText("Sortudo");
                        }
                        
                      }else{               
                           repetir = false;
                    }
            
            
            
            
        });
        
        
    }
    
    public void trocarPosicao(int cAtual, String nome){
        
        int menor = 41;
        String alvo = "none";
      
        double atualX = 0;
        double atualY = 0;
        double alvoX = 0;
        double alvoY = 0;
        
        
        for(Jogador j : lista){
            if(menor > j.getCasaAtual() && !nome.equals(j.getNome())){
                menor = j.getCasaAtual();
                alvo = j.getNome();
                
                
            }
            
        }
        
       // nao existe casa menor que a do jogador; 
       
        if(menor == 41 && alvo.equals("none") || menor > cAtual ){
            
                      if(!repetir){
                          
                        avisos.setText("Nao existe jogador atras \n do "+nome+".");
                          
                        if(vezDe + 1 < lista.size()){
                            vezDe++;
                        }else{
                         vezDe = 0;
                        }
                        
                        //passando o turno pro proximo jogador;
                        nomeJogador.setText(lista.get(vezDe).getNome());
                        
                        if(lista.get(vezDe).getTipo().equals("Jogador Comum")){
                            tipo.setText("Comum");
                        }else if(lista.get(vezDe).getTipo().equals("Jogador Azarado")){
                            tipo.setText("Azarado");
                        }else{
                            tipo.setText("Sortudo");
                        }
                        
                      }else{
  
                            avisos.setText("Nao existe jogador atras do\n"+nome+" mas repete a vez.");
 
                           repetir = false;
                    }
            
            return;
        }
        if(repetir){
            avisos.setText(nome+" trocara de lugar\ncom "+alvo+ " e repete\na vez.");
        }else{
            avisos.setText(nome+" trocara de lugar\ncom "+alvo);
            
        }
        
        // trocando os valores da casa atual
            for(Jogador j : lista){
                if(j.getNome().equals(nome)){
                    j.setCasaAtual(menor);
                }
                if(j.getNome().equals(alvo)){
                    j.setCasaAtual(cAtual);
                }
                
            }
        
        // pegando os emojis e nomes posicoes
        
        
        TranslateTransition translate1 = new TranslateTransition();
        translate1.setDuration(Duration.millis(500));
        
         TranslateTransition translate2 = new TranslateTransition();
        translate2.setDuration(Duration.millis(500));
        
        TranslateTransition translate3 = new TranslateTransition();
        translate3.setDuration(Duration.millis(500));
        
        TranslateTransition translate4 = new TranslateTransition();
        translate4.setDuration(Duration.millis(500));
        
        
        for(Node node : pane.getChildren()){
            if(node instanceof ImageView){
                if(node.getId().equals(nome)){
                    translate1.setNode(node);
                }
                if(node.getId().equals(alvo)){
                    translate3.setNode(node);
                }
            }
            if(node instanceof Text){
                if(node.getId().equals(nome)){
                    translate2.setNode(node);
                }
                if(node.getId().equals(alvo)){
                    translate4.setNode(node);
                }
            }
            if(node instanceof Circle){
                if(node.getId().equals(String.valueOf(cAtual))){
                    atualX = node.getLayoutX();
                    atualY = node.getLayoutY();
                }
                if(node.getId().equals(String.valueOf(menor))){
                    alvoX = node.getLayoutX();
                    alvoY = node.getLayoutY();
                }
            }
            
        }
        //fazendo as animacoes e movendo:
        
        translate1.setByX(alvoX - atualX);
        translate1.setByY(alvoY - atualY);
        
        translate2.setByX(alvoX - atualX);
        translate2.setByY(alvoY - atualY);
        
        translate3.setByX(atualX - alvoX);
        translate3.setByY(atualY - alvoY);
        
        translate4.setByX(atualX - alvoX);
        translate4.setByY(atualY - alvoY);
        

        translate1.play();
        translate2.play();
        translate3.play();
        translate4.play();
        
        translate4.setOnFinished(e -> {
                     
            
                      if(!repetir){
                        if(vezDe + 1 < lista.size()){
                            vezDe++;
                        }else{
                         vezDe = 0;
                        }
                        
                        //passando o turno pro proximo jogador;
                        nomeJogador.setText(lista.get(vezDe).getNome());
                        
                        if(lista.get(vezDe).getTipo().equals("Jogador Comum")){
                            tipo.setText("Comum");
                        }else if(lista.get(vezDe).getTipo().equals("Jogador Azarado")){
                            tipo.setText("Azarado");
                        }else{
                            tipo.setText("Sortudo");
                        }
                        
                      }else{
 
                           repetir = false;
                    }
            
        });
        
        
    }
 
    
    public void moverVerde(int casaAnterior, int casaAtual, String nome){
        
        //verificando se é azarado
        
        for(Jogador j : lista){
            if(j.getNome().equals(nome)){
                if(j.getClass() == JogadorAzarado.class){
                    if(!repetir){
                        avisos.setText(j.getNome()+" e jogaor azarado\nnao andara 3 casas!");
                         if(vezDe + 1 < lista.size()){
                                vezDe++;
                            }else{
                                vezDe = 0;
                            }
                        nomeJogador.setText(lista.get(vezDe).getNome());
                         
                        if(lista.get(vezDe).getTipo().equals("Jogador Comum")){
                            tipo.setText("Comum");
                        }else if(lista.get(vezDe).getTipo().equals("Jogador Azarado")){
                            tipo.setText("Azarado");
                        }else{
                            tipo.setText("Sortudo");
                        }
                         
                        
                    }else{
                        avisos.setText(j.getNome()+" e jogaor azarado\nnao andara 3 casas porem\nrepete a vez.");
                        repetir = false;
                    }
                    play.setDisable(false);
                    jogar.setOpacity(1);
                    return;
                }else{
                   avisos.setText(nome+" andara mais 3\ncasas."); 
                }
            }
        }
        
                
        SequentialTransition sequencial = new SequentialTransition();

          for(int i = casaAnterior; i < casaAtual;i++ ){
          
        PauseTransition pause = new PauseTransition(Duration.millis(500));
        
        
        TranslateTransition translate = new TranslateTransition();
        translate.setDuration(Duration.millis(500));
        
        for(Node node: pane.getChildren()){
            if(node instanceof ImageView){
                if(node.getId().equals(nomeJogador.getText())){
                    translate.setNode(node);
                        }
                    }
            }
        
        
              double antigoX = 0;
              double antigoY = 0;
              double proximoX = 0;
              double proximoY = 0;
              
            for(Node node : pane.getChildren()){
                if(node instanceof Circle){
                    
                    if(node.getId().equals((String.valueOf(i)))){
                        antigoX = ((Circle) node).getLayoutX();
                        antigoY = ((Circle) node).getLayoutY();
                    }
                    
                    if(node.getId().equals((String.valueOf( i + 1)))){
                        proximoX = ((Circle) node).getLayoutX() - antigoX;
                        proximoY = ((Circle) node).getLayoutY() - antigoY;
                    }
                }
            }  
            translate.setByX(proximoX);
            translate.setByY(proximoY);
            
            sequencial.getChildren().addAll(pause,translate);
            }
          
           SequentialTransition sequencial2 = new SequentialTransition();

          for(int i = casaAnterior; i < casaAtual;i++ ){
          
        PauseTransition pause = new PauseTransition(Duration.millis(500));
        
        
        TranslateTransition translate = new TranslateTransition();
        translate.setDuration(Duration.millis(500));
        
         for(Node node: pane.getChildren()){
            if(node instanceof Text){
                if(node.getId().equals(nomeJogador.getText())){
                    translate.setNode(node);
                        }
                    }
            }
        
        
              double antigoX = 0;
              double antigoY = 0;
              double proximoX = 0;
              double proximoY = 0;
              
            for(Node node : pane.getChildren()){
                if(node instanceof Circle){
                    
                    if(node.getId().equals((String.valueOf(i)))){
                        antigoX = ((Circle) node).getLayoutX();
                        antigoY = ((Circle) node).getLayoutY();
                    }
                    
                    if(node.getId().equals((String.valueOf( i + 1)))){
                        proximoX = ((Circle) node).getLayoutX() - antigoX;
                        proximoY = ((Circle) node).getLayoutY() - antigoY;
                    }
                }
            }  
            translate.setByX(proximoX);
            translate.setByY(proximoY);
            
            sequencial2.getChildren().addAll(pause,translate);
            }
          
          
          
          sequencial.play();
          sequencial2.play();
          sequencial2.setOnFinished(e -> {
 //------------------------------fim da movimentacao----------------------------------             
          
            play.setDisable(false);
            jogar.setOpacity(1);
          for(Jogador jogador : lista){
             
              
           if(jogador.getNome().equals(nome)){
               jogador.setCasaAtual(casaAtual);
               
               if(!repetir){
                        if(vezDe + 1 < lista.size()){
                            vezDe++;
                        }else{
                            vezDe = 0;
                        }
                        avisos.setText(" ");
                        
                        //passando o turno pro proximo jogador;
                        nomeJogador.setText(lista.get(vezDe).getNome());
                        
                        if(lista.get(vezDe).getTipo().equals("Jogador Comum")){
                            tipo.setText("Comum");
                        }else if(lista.get(vezDe).getTipo().equals("Jogador Azarado")){
                            tipo.setText("Azarado");
                        }else{
                            tipo.setText("Sortudo");
                        }
                        
                        
                    }else{
                        avisos.setText(jogador.getNome()+" repete a vez.");
                        
                        repetir = false;
                    }
               
                    }  
          
                }
       
                    });
    
          
    }

    public void transferirVitoria(){
        try{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("FXMLVitoria.fxml"));
        Parent root = loader.load();
        
        FXMLVitoriaController vitoria = loader.getController();
        
        
        
        for(Jogador jogador : lista){
            if(!jogador.getNome().equals(nomeJogador.getText())){
                vitoria.carregarJogadores(jogador);
            }
        }
        vitoria.preencherLista();
        
        for(Jogador j : lista){
            if(j.getNome().equals(nomeJogador.getText())){
                vitoria.preencherVencedor(j.getNome(), j.getEmoji(), String.valueOf(j.getCasaAtual()), String.valueOf(j.getJogadas()),j.getTipo());
                break;
            }
            
        }
        vitoria.animar();

       
        
        Scene scene = new Scene(root);
        Stage stage = (Stage) pane.getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    
            }catch (IOException e) {
                    e.printStackTrace();
         }

    } 
    
    
    
        

    public void inserirJogadores(){
             for(Jogador j : lista){
             
                 ImageView emoji = new ImageView();
                 emoji.setId(j.getNome());
                 Image image = new Image(j.getEmoji()+".png");
                 emoji.setImage(image);
                 emoji.setFitWidth(100);  
                 emoji.setFitHeight(100);
                 
                 pane.getChildren().add(emoji);
                 emoji.setLayoutX(ponto0.getLayoutX() - 50);
                 emoji.setLayoutY(ponto0.getLayoutY() - 50);
                 
                 
                Text nome = new Text();
                nome.setText(j.getNome());
                nome.setFont(Font.font("Arial Rounded MT Bold",24));
                nome.setFill(Color.WHITE);
                nome.setStrokeWidth(1);
                nome.setStroke(Color.BLACK);
                nome.setId(j.getNome());
                
                pane.getChildren().add(nome);
                nome.setLayoutX(emoji.getLayoutX() - 10);
                nome.setLayoutY(emoji.getLayoutY() + 90);
                 
                 
                 
          }
             
    }
    
}

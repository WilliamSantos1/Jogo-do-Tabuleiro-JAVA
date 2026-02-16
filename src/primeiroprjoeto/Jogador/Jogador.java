/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primeiroprjoeto.Jogador;

/**
 *
 * @author William
 */
public abstract class Jogador {
    
    protected int dado1;
    protected int dado2;
    protected int casaAtual;
    protected int jogadas;
    protected String nome;
    protected String emoji;

    public Jogador(String nome, String emoji ) {
        this.nome = nome;
        this.emoji = emoji;
        this.dado1 = 0;
        this.dado2 = 0;
        this.jogadas = 0;
        this.casaAtual = 0;
    }
    
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getEmoji(){
        return emoji;
    }
    public void setEmoji(String emoji){
        this.emoji = emoji;
    }

    public int getDado1() {
        return dado1;
    }

    public void setDado1(int dado1) {
        this.dado1 = dado1;
    }

    public int getDado2() {
        return dado2;
    }

    public void setDado2(int dado2) {
        this.dado2 = dado2;
    }

    public int getCasaAtual() {
        return casaAtual;
    }

    public void setCasaAtual(int casaAtual) {
        this.casaAtual = casaAtual;
    }
    public int getJogadas(){
        return jogadas;
    }
    public void setJogadas(int jogadas){
        this.jogadas = jogadas;
    }

    public abstract void rolarDados();
    
    public abstract String getTipo();
    
    
    
    
}

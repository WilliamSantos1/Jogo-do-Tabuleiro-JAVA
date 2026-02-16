/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primeiroprjoeto.Jogador;

import java.util.Random;

/**
 *
 * @author William
 */
public class JogadorComum extends Jogador{

    public JogadorComum(String nome, String emoji) {
        super(nome, emoji);
    }

    
    @Override
    public void rolarDados(){
        Random random = new Random();
        dado1 = random.nextInt(6) + 1;
        dado2 = random.nextInt(6) + 1;
    }
    @Override
    public String getTipo(){
        return "Jogador Comum";
    }
    
    
}

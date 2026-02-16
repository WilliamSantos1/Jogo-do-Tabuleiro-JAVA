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
public class JogadorSorte extends Jogador {

    public JogadorSorte(String nome, String emoji) {
        super(nome, emoji);
    }

    @Override
    public void rolarDados(){
        int total = 0;
        Random random = new Random();
        while(total <7){
        dado1 = random.nextInt(6) + 1;
        dado2 = random.nextInt(6) + 1;
        
        total = dado1 + dado2;
        }
    }
    @Override
    public String getTipo(){
        return "Jogador Sortudo";
    }
}

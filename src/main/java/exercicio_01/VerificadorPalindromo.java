/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercicio_01;

/**
 *
 * @author camar
 */
public class VerificadorPalindromo {
    public static boolean Palindromo(String palavra){
        String palavraTratada = palavra.replaceAll("\\s+", "").toLowerCase();
        
        Pilha<Character> pilha = new Pilha<>(palavraTratada.length());
        
        for(char c : palavraTratada.toCharArray()){
            pilha.adicionar(c);
        }
        
        StringBuilder palavraInvertida = new StringBuilder();
        while(!pilha.estaVazia()){
            palavraInvertida.append(pilha.remover());           
        }
        
        return palavraTratada.equals(palavraInvertida.toString());
    }
}

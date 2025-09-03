/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package exercicio_01;

/**
 *
 * @author camar
 */

public class Main {
    public static void main(String[] args) {

        String[] palavras = {"arara", "ovo", "radar", "Java", "Socorram me subi no onibus em Marrocos", "A mala na lama", "carro", "faculdade"};

        for (String palavra : palavras) {
            boolean resultado = VerificadorPalindromo.Palindromo(palavra);
            System.out.println("'" + palavra + "' é um palíndromo? " + (resultado ? "Sim" : "Não"));
        }
    }
}

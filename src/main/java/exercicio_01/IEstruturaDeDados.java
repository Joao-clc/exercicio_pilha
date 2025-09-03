/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package exercicio_01;

/**
 *
 * @author camar
 */
public interface IEstruturaDeDados <T> {
    // Interface que define o contrato de uma Estrutura de Dados
    void adicionar(T valor);  // Insere um elemento
    T remover();              // Remove e retorna um elemento
    int tamanho();              // Retorna o número de elementos
    boolean estaVazia();        // Verifica se está vazia
    T peek();
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercicio_01;


class Pilha<T> implements IEstruturaDeDados<T> {
    private T[] elementos;  // Array para armazenar os valores
    private int topo;         // Indica a posição do último elemento inserido

    public Pilha(int capacidade) { // 10
        this.elementos = (T[]) new Object[capacidade];
        this.topo = -1; // Pilha vazia
    }

    // Insere um novo valor no topo da pilha
    @Override
    public void adicionar(T valor) {
        if (topo == elementos.length - 1) {
            throw new RuntimeException("A pilha está cheia!");
        }
        elementos[++topo] = valor;
    }

    // Remove o valor do topo da pilha e o retorna
    @Override
    public T remover() { //pop()
        if (estaVazia()) {
            throw new RuntimeException("A pilha está vazia!");
        }
        return elementos[topo--];
    }

    // Retorna o tamanho atual da pilha
    @Override
    public int tamanho() {
        return topo + 1;
    }

    // Verifica se a pilha está vazia
    @Override
    public boolean estaVazia() {
        return topo == -1;
    }

    // Retorna o elemento do topo sem removê-lo
    @Override
    public T peek() {
        if (estaVazia()) {
            throw new RuntimeException("A pilha está vazia!");
        }
        return elementos[topo];
    }
}

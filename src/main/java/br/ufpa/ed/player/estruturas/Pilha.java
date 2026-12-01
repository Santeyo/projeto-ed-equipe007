package br.ufpa.ed.player.estruturas;

public interface Pilha<E> {
    void push(E elemento);
    E pop();
    E top();
    int size();
    boolean isEmpty();
}

package br.ufpa.ed.player.estruturas;

public interface Fila<E> {
    void enqueue(E elemento);
    E dequeue();
    E front();
    int size();
    boolean isEmpty();
}

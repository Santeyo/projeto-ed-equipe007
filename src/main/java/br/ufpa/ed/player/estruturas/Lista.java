package br.ufpa.ed.player.estruturas;

public interface Lista<E> extends Iterable<E> {
    void add(E elemento);
    void add(int indice, E elemento);
    E get(int indice);
    E set(int indice, E elemento);
    E remove(int indice);
    int size();
    boolean isEmpty();
}

package br.ufpa.ed.player.estruturas;

public class PilhaEncadeada<E> implements Pilha<E> {

    private static class No<T> {
        private T dado;
        private No<T> proximo;

        private No(T dado, No<T> proximo) {
            this.dado = dado;
            this.proximo = proximo;
        }
    }

    private No<E> topo;
    private int tamanho;

    public PilhaEncadeada() {
        this.topo = null;
        this.tamanho = 0;
    }

    @Override
    public void push(E elemento) {
        topo = new No<>(elemento, topo);
        tamanho++;
    }

    @Override
    public E pop() {
        if (isEmpty()) {
            throw new EstruturaVaziaException("A pilha está vazia.");
        }
        E valor = topo.dado;
        topo = topo.proximo;
        tamanho--;
        return valor;
    }

    @Override
    public E top() {
        if (isEmpty()) {
            throw new EstruturaVaziaException("A pilha está vazia.");
        }
        return topo.dado;
    }

    @Override
    public int size() {
        return tamanho;
    }

    @Override
    public boolean isEmpty() {
        return topo == null;
    }
}
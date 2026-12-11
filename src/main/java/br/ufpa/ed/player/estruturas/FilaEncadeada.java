package br.ufpa.ed.player.estruturas;

public class FilaEncadeada<E> implements Fila<E> {

    private static class No<E> {
        E elemento;
        No<E> proximo;

        No(E elemento) {
            this.elemento = elemento;
            this.proximo = null;
        }
    }

    private No<E> inicio;
    private No<E> fim;
    private int tamanho;

    public FilaEncadeada() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    @Override
    public void enqueue(E elemento) {
        No<E> novoNo = new No<>(elemento);
        if (isEmpty()) {
            inicio = novoNo;
        } else {
            fim.proximo = novoNo;
        }
        fim = novoNo;
        tamanho++;
    }

    @Override
    public E dequeue() {
        if (isEmpty()) {
            throw new EstruturaVaziaException("A fila está vazia.");
        }
        E elementoRemovido = inicio.elemento;
        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return elementoRemovido;
    }

    @Override
    public E front() {
        if (isEmpty()) {
            throw new EstruturaVaziaException("A fila está vazia.");
        }
        return inicio.elemento;
    }

    @Override
    public boolean isEmpty() {
        return inicio == null;
    }

    @Override
    public int size() {
        return tamanho;
    }
}

package br.ufpa.ed.player.estruturas;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ListaDuplamenteEncadeada<E> implements Lista<E> {

    private static class No<E> {
        E elemento;
        No<E> anterior;
        No<E> proximo;

        No(E elemento) {
            this.elemento = elemento;
        }
    }

    private No<E> inicio;
    private No<E> fim;
    private int tamanho;

    public ListaDuplamenteEncadeada() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    @Override
    public void add(E elemento) {
        No<E> novoNo = new No<>(elemento);
        if (isEmpty()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.proximo = novoNo;
            novoNo.anterior = fim;
            fim = novoNo;
        }
        tamanho++;
    }

    @Override
    public void add(int indice, E elemento) {
        if (indice < 0 || indice > tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido para inserção: " + indice);
        }

        if (indice == tamanho) {
            add(elemento);
            return;
        }

        No<E> novoNo = new No<>(elemento);

        if (indice == 0) {
            novoNo.proximo = inicio;
            inicio.anterior = novoNo;
            inicio = novoNo;
        } else {
            No<E> atual = buscarNo(indice);
            No<E> anterior = atual.anterior;

            novoNo.anterior = anterior;
            novoNo.proximo = atual;
            anterior.proximo = novoNo;
            atual.anterior = novoNo;
        }
        tamanho++;
    }

    @Override
    public E get(int indice) {
        verificarNaoVazia();
        verificarIndice(indice);
        return buscarNo(indice).elemento;
    }

    @Override
    public E set(int indice, E elemento) {
        verificarNaoVazia();
        verificarIndice(indice);
        No<E> alvo = buscarNo(indice);
        E antigo = alvo.elemento;
        alvo.elemento = elemento;
        return antigo;
    }

    @Override
    public E remove(int indice) {
        verificarNaoVazia();
        verificarIndice(indice);

        No<E> removido;

        if (tamanho == 1) {
            removido = inicio;
            inicio = null;
            fim = null;
        } else if (indice == 0) {
            removido = inicio;
            inicio = inicio.proximo;
            inicio.anterior = null;
        } else if (indice == tamanho - 1) {
            removido = fim;
            fim = fim.anterior;
            fim.proximo = null;
        } else {
            removido = buscarNo(indice);
            removido.anterior.proximo = removido.proximo;
            removido.proximo.anterior = removido.anterior;
        }

        tamanho--;
        return removido.elemento;
    }

    @Override
    public int size() {
        return tamanho;
    }

    @Override
    public boolean isEmpty() {
        return tamanho == 0;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private No<E> atual = inicio;

            @Override
            public boolean hasNext() {
                return atual != null;
            }

            @Override
            public E next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("Não há mais elementos na lista.");
                }
                E dado = atual.elemento;
                atual = atual.proximo;
                return dado;
            }
        };
    }

    private No<E> buscarNo(int indice) {
        No<E> atual;
        if (indice < tamanho / 2) {
            atual = inicio;
            for (int i = 0; i < indice; i++) {
                atual = atual.proximo;
            }
        } else {
            atual = fim;
            for (int i = tamanho - 1; i > indice; i--) {
                atual = atual.anterior;
            }
        }
        return atual;
    }

    private void verificarNaoVazia() {
        if (isEmpty()) {
            throw new EstruturaVaziaException("A lista está vazia.");
        }
    }

    private void verificarIndice(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Índice fora dos limites: " + indice);
        }
    }
}

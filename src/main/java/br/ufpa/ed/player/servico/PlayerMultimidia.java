package br.ufpa.ed.player.servico;

import br.ufpa.ed.player.estruturas.Lista;
import br.ufpa.ed.player.estruturas.Fila;
import br.ufpa.ed.player.estruturas.Pilha;
import br.ufpa.ed.player.modelo.Midia;

public class PlayerMultimidia {
    private Lista<Midia> playlist;
    private Fila<Midia> tocarDepois;
    private Pilha<Midia> historico;
    private Midia midiaAtual;
    private int indiceAtual;
    private boolean repetir;

    public PlayerMultimidia(Lista<Midia> playlist, Fila<Midia> tocarDepois, Pilha<Midia> historico) {
        this.playlist = playlist;
        this.tocarDepois = tocarDepois;
        this.historico = historico;
        this.midiaAtual = null;
        this.indiceAtual = -1;
        this.repetir = false;
    }

    public void proximaMidia() {
        if (midiaAtual != null) {
            historico.push(midiaAtual);
        }

        if (!tocarDepois.isEmpty()) {
            midiaAtual = tocarDepois.dequeue();
            return;
        }

        if (indiceAtual + 1 < playlist.size()) {
            indiceAtual++;
            midiaAtual = playlist.get(indiceAtual);
        } else if (repetir && !playlist.isEmpty()) {
            indiceAtual = 0;
            midiaAtual = playlist.get(0);
        } else {
            midiaAtual = null;
            System.out.println("Fim da playlist. Nenhuma midia em reproducao.");
        }
    }

    public void adicionarNaFila(Midia m) {
        if (m != null) {
            tocarDepois.enqueue(m);
        }
    }

    public void voltarMidia() {
        if (historico.isEmpty()) {
            System.out.println("Historico vazio. Nao ha midia anterior.");
            return;
        }
        midiaAtual = historico.pop();

        // Percorre com Iterator em O(n) para reposicionar o índice sem chamar get(i) no laço
        int i = 0;
        for (Midia m : playlist) {
            if (m == midiaAtual) {
                indiceAtual = i;
                break;
            }
            i++;
        }
    }

    public void listarPlaylist() {
        if (playlist.isEmpty()) {
            System.out.println("A playlist esta vazia.");
            return;
        }
        int i = 0;
        for (Midia m : playlist) {
            System.out.println("[" + i + "] " + m);
            i++;
        }
    }

    public void alternarRepetir() {
        repetir = !repetir;
        System.out.println("Modo repetir: " + (repetir ? "LIGADO" : "DESLIGADO"));
    }

    public Midia getMidiaAtual() {
        return midiaAtual;
    }

    public boolean isRepetir() {
        return repetir;
    }
}

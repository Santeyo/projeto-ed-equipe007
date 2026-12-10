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
            midiaAtual.reproduzir();
            return;
        }

        if (indiceAtual + 1 < playlist.size()) {
            indiceAtual++;
            midiaAtual = playlist.get(indiceAtual);
            midiaAtual.reproduzir();
        } else if (repetir && playlist.size() > 0) {
            indiceAtual = 0;
            midiaAtual = playlist.get(0);
            midiaAtual.reproduzir();
        } else {
            midiaAtual = null;
        }
    }

    public void adicionarNaFila(Midia m) {
        if (m != null) {
            tocarDepois.enqueue(m);
        }
    }

    public void voltarMidia() {
        if (historico.isEmpty()) {
            return;
        }
        midiaAtual = historico.pop();
        midiaAtual.reproduzir();

        // Reposiciona o índice, para o "próxima" não pular músicas
        for (int i = 0; i < playlist.size(); i++) {
            if (playlist.get(i) == midiaAtual) {
                indiceAtual = i;
                break;
            }
        }
    }

    public void listarPlaylist() {
        for (int i = 0; i < playlist.size(); i++) {
            System.out.println(playlist.get(i));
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

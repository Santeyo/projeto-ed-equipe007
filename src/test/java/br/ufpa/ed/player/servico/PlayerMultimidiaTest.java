package br.ufpa.ed.player.servico;

import br.ufpa.ed.player.estruturas.Fila;
import br.ufpa.ed.player.estruturas.FilaEncadeada;
import br.ufpa.ed.player.estruturas.Lista;
import br.ufpa.ed.player.estruturas.ListaDuplamenteEncadeada;
import br.ufpa.ed.player.estruturas.Pilha;
import br.ufpa.ed.player.estruturas.PilhaEncadeada;
import br.ufpa.ed.player.modelo.Audio;
import br.ufpa.ed.player.modelo.Imagem;
import br.ufpa.ed.player.modelo.Midia;
import br.ufpa.ed.player.modelo.Video;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerMultimidiaTest {

    private Lista<Midia> playlist;
    private Fila<Midia> tocarDepois;
    private Pilha<Midia> historico;
    private PlayerMultimidia player;

    private Midia video1;
    private Midia audio2;
    private Midia imagem3;

    @BeforeEach
    void setUp() {
        playlist = new ListaDuplamenteEncadeada<>();
        tocarDepois = new FilaEncadeada<>();
        historico = new PilhaEncadeada<>();

        video1 = new Video("Aula ED", "Prof. UFPA", 600, "1080p");
        audio2 = new Audio("Trilha Lo-Fi", "BeatMaker", 180, "MP3");
        imagem3 = new Imagem("Diagrama Pilha", "Equipe 007", 10, "1920x1080");

        playlist.add(video1);
        playlist.add(audio2);
        playlist.add(imagem3);

        player = new PlayerMultimidia(playlist, tocarDepois, historico);
    }

    @Test
    void devePriorizarFilaTocarDepoisAntesDaPlaylist() {
        player.proximaMidia(); // Começa tocando video1 (índice 0)
        assertEquals(video1, player.getMidiaAtual());

        // Adiciona imagem3 na fila prioritária "Reproduzir a seguir"
        player.adicionarNaFila(imagem3);

        // A próxima mídia deve ser imagem3 (da fila), e não audio2 (da playlist)
        player.proximaMidia();
        assertEquals(imagem3, player.getMidiaAtual());

        // Depois que a fila esvazia, retoma a playlist de onde parou (audio2)
        player.proximaMidia();
        assertEquals(audio2, player.getMidiaAtual());
    }

    @Test
    void deveVoltarParaMidiaAnteriorUsandoPilhaDeHistorico() {
        player.proximaMidia(); // Toca video1
        player.proximaMidia(); // Joga video1 no histórico e toca audio2
        assertEquals(audio2, player.getMidiaAtual());

        // Ao voltar, deve recuperar video1 da pilha de histórico
        player.voltarMidia();
        assertEquals(video1, player.getMidiaAtual());

        // Ao avançar novamente, deve seguir para audio2 sem pular faixas
        player.proximaMidia();
        assertEquals(audio2, player.getMidiaAtual());
    }

    @Test
    void deveReiniciarPlaylistQuandoModoRepetirEstiverLigado() {
        player.alternarRepetir();
        assertTrue(player.isRepetir());

        player.proximaMidia(); // video1
        player.proximaMidia(); // audio2
        player.proximaMidia(); // imagem3 (última da playlist)
        assertEquals(imagem3, player.getMidiaAtual());

        // Como repetir está ligado, a próxima volta para o início (video1)
        player.proximaMidia();
        assertEquals(video1, player.getMidiaAtual());
    }
}

package br.ufpa.ed.player.estruturas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PilhaTest {

    private Pilha<String> pilha;

    @BeforeEach
    void setUp() {
        pilha = new PilhaEncadeada<>();
    }

    @Test
    void deveRemoverElementosNaOrdemLifo() {
        pilha.push("A");
        pilha.push("B");
        pilha.push("C");

        assertEquals("C", pilha.pop());
        assertEquals("B", pilha.pop());
        assertEquals("A", pilha.pop());
        assertTrue(pilha.isEmpty());
    }

    @Test
    void deveAtualizarTamanhoAoInserirERemover() {
        assertEquals(0, pilha.size());

        pilha.push("A");
        pilha.push("B");
        assertEquals(2, pilha.size());

        pilha.pop();
        assertEquals(1, pilha.size());

        pilha.pop();
        assertEquals(0, pilha.size());
    }

    @Test
    void deveIniciarVaziaEDeixarDeEstarVaziaAposInsercao() {
        assertTrue(pilha.isEmpty());

        pilha.push("Elemento");

        assertFalse(pilha.isEmpty());
    }

    @Test
    void deveLancarExcecaoAoRemoverDeUmaPilhaVazia() {
        assertThrows(EstruturaVaziaException.class, () -> pilha.pop());
    }

    @Test
    void deveLancarExcecaoAoConsultarTopoDeUmaPilhaVazia() {
        assertThrows(EstruturaVaziaException.class, () -> pilha.top());
    }
}

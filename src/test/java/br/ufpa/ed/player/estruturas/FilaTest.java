package br.ufpa.ed.player.estruturas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FilaTest {

    private FilaEncadeada<Integer> fila;

    @BeforeEach
    void setUp() {
        fila = new FilaEncadeada<>();
    }

    @Test
    void testOrdemFIFO() {
        fila.enqueue(10);
        fila.enqueue(20);
        fila.enqueue(30);

        assertEquals(10, fila.dequeue());
        assertEquals(20, fila.dequeue());
        assertEquals(30, fila.dequeue());
    }

    @Test
    void testTamanho() {
        assertEquals(0, fila.size());
        fila.enqueue(1);
        fila.enqueue(2);
        assertEquals(2, fila.size());
    }

    @Test
    void testFilaVazia() {
        assertTrue(fila.isEmpty());
        fila.enqueue(99);
        assertFalse(fila.isEmpty());
    }

    @Test
    void testExcecaoDequeueEmFilaVazia() {
        assertThrows(EstruturaVaziaException.class, () -> {
            fila.dequeue();
        });
    }

    @Test
    void testExcecaoFrontEmFilaVazia() {
        assertThrows(EstruturaVaziaException.class, () -> {
            fila.front();
        });
    }
}

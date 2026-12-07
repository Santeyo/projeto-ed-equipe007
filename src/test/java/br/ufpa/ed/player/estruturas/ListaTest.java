package br.ufpa.ed.player.estruturas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ListaTest {

    private Lista<String> lista;

    @BeforeEach
    void setUp() {
        lista = new ListaDuplamenteEncadeada<>();
    }

    @Test
    void deveAdicionarNoInicioMeioEFim() {
        lista.add("B");          // [B]
        lista.add(0, "A");       // [A, B]
        lista.add(2, "D");       // [A, B, D]
        lista.add(2, "C");       // [A, B, C, D]

        assertEquals(4, lista.size());
        assertEquals("A", lista.get(0));
        assertEquals("B", lista.get(1));
        assertEquals("C", lista.get(2));
        assertEquals("D", lista.get(3));
    }

    @Test
    void deveSubstituirElementoComSet() {
        lista.add("Video 1");
        lista.add("Audio 2");

        String anterior = lista.set(1, "Imagem 2");

        assertEquals("Audio 2", anterior);
        assertEquals("Imagem 2", lista.get(1));
        assertEquals(2, lista.size());
    }

    @Test
    void deveRemoverDoInicioMeioEFim() {
        lista.add("10");
        lista.add("20");
        lista.add("30");
        lista.add("40");

        assertEquals("20", lista.remove(1)); // remove do meio -> [10, 30, 40]
        assertEquals("10", lista.remove(0)); // remove do início -> [30, 40]
        assertEquals("40", lista.remove(1)); // remove do fim -> [30]

        assertEquals(1, lista.size());
        assertEquals("30", lista.get(0));

        assertEquals("30", lista.remove(0)); // esvazia -> []
        assertTrue(lista.isEmpty());
    }

    @Test
    void devePercorrerElementosComIterator() {
        lista.add("Primeiro");
        lista.add("Segundo");
        lista.add("Terceiro");

        StringBuilder concatenado = new StringBuilder();
        for (String item : lista) {
            concatenado.append(item).append("-");
        }

        assertEquals("Primeiro-Segundo-Terceiro-", concatenado.toString());
    }

    @Test
    void deveLancarExcecoesParaListaVaziaEIndicesInvalidos() {
        assertThrows(EstruturaVaziaException.class, () -> lista.get(0));
        assertThrows(EstruturaVaziaException.class, () -> lista.remove(0));
        assertThrows(EstruturaVaziaException.class, () -> lista.set(0, "X"));

        lista.add("Unico");

        assertThrows(IndexOutOfBoundsException.class, () -> lista.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.add(2, "Invalido"));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.remove(1));
    }
}

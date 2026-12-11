package br.ufpa.ed.player.servico;

import br.ufpa.ed.player.estruturas.Lista;
import br.ufpa.ed.player.estruturas.ListaDuplamenteEncadeada;
import br.ufpa.ed.player.modelo.Audio;
import br.ufpa.ed.player.modelo.Imagem;
import br.ufpa.ed.player.modelo.Midia;
import br.ufpa.ed.player.modelo.Video;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class LeitorCSV {

    public static Lista<Midia> carregar(String caminhoArquivo) {
        Lista<Midia> lista = new ListaDuplamenteEncadeada<>();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(caminhoArquivo), StandardCharsets.UTF_8))) {

            String linha = br.readLine(); // Pula o cabeçalho (tipo;titulo;autor;duracao;extra)

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linha.split(";");
                if (partes.length < 5) {
                    continue;
                }

                String tipo = partes[0].trim().toUpperCase();
                String titulo = partes[1].trim();
                String autor = partes[2].trim();
                int duracao = Integer.parseInt(partes[3].trim());
                String extra = partes[4].trim();

                switch (tipo) {
                    case "VIDEO":
                        lista.add(new Video(titulo, autor, duracao, extra));
                        break;
                    case "AUDIO":
                        lista.add(new Audio(titulo, autor, duracao, extra));
                        break;
                    case "IMAGEM":
                        lista.add(new Imagem(titulo, autor, duracao, extra));
                        break;
                    default:
                        System.out.println("Tipo de mídia desconhecido ignorado: " + tipo);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo CSV: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Erro de formato numérico na duração do CSV: " + e.getMessage());
        }

        return lista;
    }
}

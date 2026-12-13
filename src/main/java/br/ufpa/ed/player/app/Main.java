package br.ufpa.ed.player.app;

import br.ufpa.ed.player.estruturas.Fila;
import br.ufpa.ed.player.estruturas.FilaEncadeada;
import br.ufpa.ed.player.estruturas.Lista;
import br.ufpa.ed.player.estruturas.Pilha;
import br.ufpa.ed.player.estruturas.PilhaEncadeada;
import br.ufpa.ed.player.modelo.Audio;
import br.ufpa.ed.player.modelo.Imagem;
import br.ufpa.ed.player.modelo.Midia;
import br.ufpa.ed.player.modelo.Video;
import br.ufpa.ed.player.servico.LeitorCSV;
import br.ufpa.ed.player.servico.PlayerMultimidia;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, "UTF-8");

        // 1. Carrega a playlist inicial do CSV
        Lista<Midia> playlist = LeitorCSV.carregar("dados/exemplo.csv");
        Fila<Midia> tocarDepois = new FilaEncadeada<>();
        Pilha<Midia> historico = new PilhaEncadeada<>();

        PlayerMultimidia player = new PlayerMultimidia(playlist, tocarDepois, historico);

        System.out.println("==================================================");
        System.out.println("   PLAYER MULTIMIDIA HIBRIDO - EQUIPE 007 (UFPA)  ");
        System.out.println("==================================================");
        System.out.println("Catalogo carregado: " + playlist.size() + " midias.");

        int opcao = -1;

        while (opcao != 0) {
            exibirStatusAtual(player);
            exibirMenu();

            try {
                System.out.print("Escolha uma opcao: ");
                opcao = Integer.parseInt(scanner.nextLine().trim());
                System.out.println();

                switch (opcao) {
                    case 1:
                        // Acao Principal 1: Reproduzir proxima midia (Fila prioritaria -> Lista)
                        player.proximaMidia();
                        if (player.getMidiaAtual() != null) {
                            System.out.println(">> Reproduzindo agora: " + player.getMidiaAtual());
                        }
                        break;

                    case 2:
                        // Acao Principal 2: Adicionar midia da playlist a fila "Reproduzir a seguir"
                        if (playlist.isEmpty()) {
                            System.out.println("A playlist esta vazia.");
                            break;
                        }
                        player.listarPlaylist();
                        System.out.print("Digite o indice da midia para colocar na fila: ");
                        int idxFila = Integer.parseInt(scanner.nextLine().trim());
                        Midia escolhida = playlist.get(idxFila);
                        player.adicionarNaFila(escolhida);
                        System.out.println("[OK] Adicionada a fila 'Reproduzir a seguir': " + escolhida.getTitulo());
                        break;

                    case 3:
                        // Acao Principal 3: Voltar para a midia anterior (Pilha de historico)
                        Midia antesDeVoltar = player.getMidiaAtual();
                        player.voltarMidia();
                        if (player.getMidiaAtual() != null && player.getMidiaAtual() != antesDeVoltar) {
                            System.out.println("<< Voltando para: " + player.getMidiaAtual());
                        }
                        break;

                    case 4:
                        System.out.println("--- PLAYLIST ATUAL ---");
                        player.listarPlaylist();
                        break;

                    case 5:
                        inserirNovaMidiaNaPlaylist(scanner, playlist);
                        break;

                    case 6:
                        player.alternarRepetir();
                        break;

                    case 0:
                        System.out.println("Encerrando o Player Multimidia. Ate logo!");
                        break;

                    default:
                        System.out.println("Opcao invalida! Digite um numero entre 0 e 6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida! Digite apenas numeros inteiros.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Indice fora dos limites da playlist! Verifique o numero informado.");
            } catch (Exception e) {
                System.out.println("Aviso: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void exibirStatusAtual(PlayerMultimidia player) {
        System.out.println("\n--------------------------------------------------");
        if (player.getMidiaAtual() != null) {
            System.out.println("NO AR: " + player.getMidiaAtual());
        } else {
            System.out.println("NO AR: [Nenhuma midia em reproducao]");
        }
        System.out.println("Modo Repetir: " + (player.isRepetir() ? "LIGADO" : "DESLIGADO"));
        System.out.println("--------------------------------------------------");
    }

    private static void exibirMenu() {
        System.out.println("1. [>] Reproduzir proxima midia (Fila / Playlist)");
        System.out.println("2. [+] Adicionar midia a fila 'Reproduzir a seguir'");
        System.out.println("3. [<] Voltar para midia anterior (Historico)");
        System.out.println("4. [*] Listar todas as midias da playlist");
        System.out.println("5. [#] Inserir nova midia em uma posicao da playlist");
        System.out.println("6. [R] Alternar modo repetir");
        System.out.println("0. [X] Sair");
    }

    private static void inserirNovaMidiaNaPlaylist(Scanner scanner, Lista<Midia> playlist) {
        System.out.print("Tipo de midia (1 = VIDEO, 2 = AUDIO, 3 = IMAGEM): ");
        int tipo = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Titulo: ");
        String titulo = scanner.nextLine().trim();

        System.out.print("Autor: ");
        String autor = scanner.nextLine().trim();

        System.out.print("Duracao (em segundos): ");
        int duracao = Integer.parseInt(scanner.nextLine().trim());

        Midia novaMidia;
        switch (tipo) {
            case 1:
                System.out.print("Resolucao (ex: 1080p): ");
                String resVideo = scanner.nextLine().trim();
                novaMidia = new Video(titulo, autor, duracao, resVideo);
                break;
            case 2:
                System.out.print("Formato (ex: MP3, FLAC): ");
                String formato = scanner.nextLine().trim();
                novaMidia = new Audio(titulo, autor, duracao, formato);
                break;
            case 3:
                System.out.print("Resolucao (ex: 1920x1080): ");
                String resImg = scanner.nextLine().trim();
                novaMidia = new Imagem(titulo, autor, duracao, resImg);
                break;
            default:
                System.out.println("Tipo invalido! Operacao cancelada.");
                return;
        }

        System.out.print("Posicao para inserir (0 ate " + playlist.size() + "): ");
        int posicao = Integer.parseInt(scanner.nextLine().trim());

        playlist.add(posicao, novaMidia);
        System.out.println("[OK] Midia inserida com sucesso na posicao " + posicao + "!");
    }
}

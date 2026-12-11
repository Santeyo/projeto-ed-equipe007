package br.ufpa.ed.player.modelo;

public class Imagem extends Midia {
    private String resolucao;

    public Imagem(String titulo, String autor, int duracaoExtra, String resolucao) {
        super(titulo, autor, duracaoExtra);
        this.resolucao = resolucao;
    }

    public String getResolucao() {
        return resolucao;
    }

    public void setResolucao(String resolucao) {
        this.resolucao = resolucao;
    }

    @Override
    public String getTipo() {
        return "IMAGEM";
    }

    @Override
    public String descreverDetalhes() {
        return "[Resolução: " + resolucao + "]";
    }
}

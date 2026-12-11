package br.ufpa.ed.player.modelo;

public class Audio extends Midia {
    private String formato;

    public Audio(String titulo, String autor, int duracaoExtra, String formato) {
        super(titulo, autor, duracaoExtra);
        this.formato = formato;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    @Override
    public String getTipo() {
        return "AUDIO";
    }

    @Override
    public String descreverDetalhes() {
        return "[Formato: " + formato + "]";
    }
}

package br.ufpa.ed.player.modelo;

public abstract class Midia {
    private String titulo;
    private String autor;
    private int duracaoExtra;

    public Midia(String titulo, String autor, int duracaoExtra) {
        this.titulo = titulo;
        this.autor = autor;
        this.duracaoExtra = duracaoExtra;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getDuracaoExtra() {
        return duracaoExtra;
    }

    public void setDuracaoExtra(int duracaoExtra) {
        this.duracaoExtra = duracaoExtra;
    }

    public abstract String getTipo();

    public abstract String descreverDetalhes();

    @Override
    public String toString() {
        return getTipo() + ": " + titulo + " - " + autor + " (" + duracaoExtra + ") " + descreverDetalhes();
    }
}

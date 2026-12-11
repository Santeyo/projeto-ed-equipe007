package br.ufpa.ed.player.modelo;

public class Audio extends Midia {
    private int bitrateKbps;

    public Audio(String titulo, String autor, int duracaoExtra, int bitrateKbps) {
        super(titulo, autor, duracaoExtra);
        this.bitrateKbps = bitrateKbps;
    }

    public int getBitrateKbps() {
        return bitrateKbps;
    }

    public void setBitrateKbps(int bitrateKbps) {
        this.bitrateKbps = bitrateKbps;
    }

    @Override
    public String getTipo() {
        return "AUDIO";
    }

    @Override
    public String descreverDetalhes() {
        return "[Bitrate: " + bitrateKbps + " kbps]";
    }
}

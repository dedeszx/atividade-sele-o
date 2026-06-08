public class Jogador {
    public String nome;
    public int numero;
    public int gols;
    public int ass;
    public String posicao;
    public void marcargol() {
        gols++;
    }
    @Override
    public String toString() {
        return nome + " #" + numero + " - " + posicao + " - Gols: " + gols;
    }
        
    }



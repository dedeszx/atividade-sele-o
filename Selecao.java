public import java.util.ArrayList;

public class Selecao {

    String pais;
    String tecnico;

    ArrayList<Jogador> jogadores = new ArrayList<>();

    public Selecao(String pais, String tecnico) {
        this.pais = pais;
        this.tecnico = tecnico;
    }

    public void adicionarJogador(Jogador jogador) {
        jogadores.add(jogador);
    }

    public void exibirEscalacao() {
        System.out.println("Seleção: " + pais);

        for (Jogador j : jogadores) {
            System.out.println(j);
        }
    }
} {
    
}

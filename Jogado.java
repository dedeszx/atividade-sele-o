public class Jogado {
    public static void main(String[] args) {
        Jogador jogador = new Jogador();
        jogador.nome = "Neymar";
        jogador.numero = 10;
        jogador.gols = 452;
        jogador.posicao = "Atacante";

        Jogador jogador1 = new Jogador();
        jogador1.nome = "Vini Jr";
        jogador1.numero = 7;
        jogador1.gols = 127;
        jogador1.posicao = "Ponta";

        Jogador jogador2 = new Jogador();
        jogador2.nome = "Endrick";
        jogador2.numero = 14;
        jogador2.gols = 77;
        jogador2.posicao = "Centro-avante";

        System.out.println(jogador);
        System.out.println(jogador1);
        System.out.println(jogador2);

        jogador2.marcargol();
        jogador1.marcargol();

        System.out.println("Após marcar um gol:");
        System.out.println(jogador2);
        jogador2.marcargol();
           System.out.println("Após marcar um gol:");
        System.out.println(jogador2);
           System.out.println("Após marcar um gol:");
        System.out.println(jogador1);
    }
}

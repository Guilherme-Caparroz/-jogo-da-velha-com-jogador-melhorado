import java.util.Random;
import java.util.Scanner;

class JogoDaVelha {

    private Jogador jogador1;
    private Jogador jogador2;
    private Tabuleiro tabuleiro;

    public JogoDaVelha(Jogador jogador1, Jogador jogador2, Tabuleiro tabuleiro)
    {
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        this.tabuleiro = tabuleiro;
    }

    public static void main(String args[])
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        char simboloHumano;

        System.out.print("Escolha seu símbolo (X ou O): ");
        simboloHumano = Character.toUpperCase(scanner.next().charAt(0));

        while (simboloHumano != 'X' && simboloHumano != 'O')
        {
            System.out.print("Símbolo inválido. Escolha X ou O: ");
            simboloHumano = Character.toUpperCase(scanner.next().charAt(0));
        }

        char simboloMaquina = (simboloHumano == 'X') ? 'O' : 'X';

        Jogador jogador1 = new JogadorHumano(simboloHumano, scanner);
        Jogador jogador2 = new JogadorMaquina(simboloMaquina, random);
        Tabuleiro tabuleiro = new Tabuleiro();

        JogoDaVelha jogoDaVelha = new JogoDaVelha(jogador1, jogador2, tabuleiro);
        jogoDaVelha.iniciar();
    }

    private void iniciar()
    {
        boolean vezJogador1 = true;

        while (!tabuleiro.acabouOJogo())
        {
            if (vezJogador1)
            {
                System.out.println("Jogador 1");
                jogador1.fazerJogada(tabuleiro);
            }
            else
            {
                System.out.println("Jogador 2");
                jogador2.fazerJogada(tabuleiro);
            }

            if (tabuleiro.haUmVencedor())
            {
                if (vezJogador1)
                    System.out.println("O jogador 1 ganhou");
                else
                    System.out.println("O jogador 2 ganhou");

                System.out.println("Criado por Guilherme");
                return;
            }

            vezJogador1 = !vezJogador1;
        }

        System.out.println("O jogo terminou empatado.");
        System.out.println("Criado por Guilherme");
    }
}
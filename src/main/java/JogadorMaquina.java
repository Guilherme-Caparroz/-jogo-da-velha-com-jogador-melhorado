import java.util.Random;

public class JogadorMaquina extends Jogador {
    private Random random;

    public JogadorMaquina(char simbolo, Random random) {
        super(simbolo);
        this.random = random;
    }

    @Override
    public void fazerJogada(Tabuleiro tabuleiro) {
        int linha, coluna;

        do {
            linha = random.nextInt(0, 3);
            coluna = random.nextInt(0, 3);
        }
        while (!tabuleiro.jogar(simbolo, linha, coluna));

        System.out.println("Máquina jogou: " + linha + ", " + coluna);
    }
}
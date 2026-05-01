import java.util.Scanner;

public class JogadorHumano extends Jogador {
    private Scanner scanner;

    public JogadorHumano(char simbolo, Scanner scanner) {
        super(simbolo);
        this.scanner = scanner;
    }

    @Override
    public void fazerJogada(Tabuleiro tabuleiro) {
        int linha, coluna;

        do {
            System.out.print("Digite a linha (0, 1 ou 2): ");
            linha = scanner.nextInt();

            System.out.print("Digite a coluna (0, 1 ou 2): ");
            coluna = scanner.nextInt();
        }
        while (!tabuleiro.jogar(simbolo, linha, coluna));
    }
}
import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("\nCAMPO MINADO");

        int linhas = 0, colunas = 0;
        while (linhas < 2 || colunas < 2) {
            System.out.print("\nColoque o número de linhas (mínimo 2): ");
            linhas = input.nextInt();
            System.out.print("Coloque o número de colunas (mínimo 2): ");
            colunas = input.nextInt();
            if (linhas < 2 || colunas < 2) {
                System.out.println("\nDimensão inválida, A matriz deve ter no mínimo 2x2.\n");
            }
        }

        int totalCelulas = linhas * colunas;
        int bombas = 0;
        while (bombas <= 0 || bombas >= totalCelulas) {
            System.out.print("\nInforme a quantidade de bombas (Tem que ser entre 1 e " + (totalCelulas - 1) + "): ");
            bombas = input.nextInt();
            if (bombas <= 0 || bombas >= totalCelulas) {
                System.out.println("Quantidade de bombas inválida\n");
            }
        }

        System.out.println("=======================\n");
        int[][] matriz = new int[linhas][colunas];
        int bombasAlocadas = 0;

        while (bombasAlocadas < bombas) {
            int rLinha = rand.nextInt(linhas);
            int rColuna = rand.nextInt(colunas);

            if (matriz[rLinha][rColuna] != -1) {
                matriz[rLinha][rColuna] = -1;
                bombasAlocadas++;
            }
        }

        int pontuacaoMaxima = totalCelulas - bombas;
        int acertos = 0;
        boolean encontrouBomba = false;

        while (acertos < pontuacaoMaxima && !encontrouBomba) {
            System.out.println("\nTabuleiro Atual");
            
            for (int i = 0; i < linhas; i++) {
                System.out.print("[ ");
                for (int j = 0; j < colunas; j++) {
                    if (matriz[i][j] == 1) {
                        System.out.print("x ");
                    } else {
                        System.out.print("_ ");
                    }
                }
                System.out.println("]");
            }

            System.out.print("\nEscolha uma linha (0 a " + (linhas - 1) + "): ");
            int lEscolha = input.nextInt();
            System.out.print("Escolha uma coluna (0 a " + (colunas - 1) + "): ");
            int cEscolha = input.nextInt();

            if (lEscolha < 0 || lEscolha >= linhas || cEscolha < 0 || cEscolha >= colunas) {
                System.out.println("\nPosição fora do tabuleiro, Tente novamente.");
                continue;
            }

            if (matriz[lEscolha][cEscolha] == 1) {
                System.out.println("\nVocê já escolheu essa posição marcada com x, Escolha outra.");
                continue;
            }

            if (matriz[lEscolha][cEscolha] == -1) {
                encontrouBomba = true;
            } else {
                matriz[lEscolha][cEscolha] = 1;
                acertos++;

                boolean bombaAoRedor = false;
                for (int i = lEscolha - 1; i <= lEscolha + 1; i++) {
                    for (int j = cEscolha - 1; j <= cEscolha + 1; j++) {
                        if (i >= 0 && i < linhas && j >= 0 && j < colunas) {
                            if (!(i == lEscolha && j == cEscolha) && matriz[i][j] == -1) {
                                bombaAoRedor = true;
                            }
                        }
                    }
                }

                if (bombaAoRedor) {
                    System.out.println("\n-> Cuidado: a bomba tá próxima");
                }
            }
        }

        System.out.println("\n=======================\n");
        if (encontrouBomba) {
            System.out.println("Game Over -_-\n");
        } else {
            System.out.println("Parabéns, você ganhou o jogo, tu é mesmo o fodão no campo minado\n");
        }

        System.out.println("Pontuação final: " + acertos + " ponto(s).");
        System.out.println("Tabuleiro Final:");
        
        for (int i = 0; i < linhas; i++) {
            System.out.print("[ ");
            for (int j = 0; j < colunas; j++) {
                if (matriz[i][j] == -1) {
                    System.out.print("b ");
                } else if (matriz[i][j] == 1) {
                    System.out.print("x ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println("]");
        }

    }
}

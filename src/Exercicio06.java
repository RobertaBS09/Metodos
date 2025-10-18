
import java.util.Random;

public class Exercicio06 {
    public static void main(String[] args) {
        int[][] matriz = new int[3][3];
        int[] maior = new int[3];
        preencher(matriz);
        imprimir(matriz);
        maiorVL(matriz, maior);
        impressaoMaiorVL(matriz, maior);
    }

    public static void preencher(int[][] matriz) {
        Random rd = new Random();
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                matriz[linha][coluna] = rd.nextInt(0, 10);
            }
        }
    }

    public static void imprimir(int[][] matriz) {
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                System.out.print(matriz[linha][coluna] + " ");
            }
            System.out.println();
        }
    }

    public static void maiorVL(int[][] matriz, int[] maior) {
        for (int linha = 0; linha < matriz.length; linha++) {
            maior[linha] = 0;
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                if (matriz[linha][coluna] > maior[linha]) {
                    maior[linha] = matriz[linha][coluna];
                }
            }
        }
    }

    public static void impressaoMaiorVL(int[][] matriz, int[] maior) {
        for (int linha = 0; linha < matriz.length; linha++) {
            System.out.println(" O maior valor da linha " + (linha + 1) + " é: " + maior[linha]);
        }
    }
}

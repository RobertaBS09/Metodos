
import java.util.Random;

public class Exercicio07 {
    public static void main(String[] args) {
        int []v =new int[10];
        double mediA;
        preencher(v);
        imprimir(v);
        mediA=media(v);
        System.out.println("\nMedia: "+ mediA);
        double desvio = desvioPadraoAmostral(v, mediA);
        System.out.printf("Desvio padrão amostral: %.4f%n", desvio);
    }
    public static void preencher(int[]v){
        Random rd =new Random();
        for (int i=0;i<v.length;i++){
            v[i]= rd.nextInt(1,100);
        }
    }
    public static void imprimir(int[]v){
        for (int i:v){
            System.out.print(i+" ");
        }
    }
    public static double media(int[]v){
        int soma=0;
        double mediA;
        for (int i:v){
            soma+=i;
        }
        mediA=(double) soma/v.length;
        return mediA;

    }
    public static double desvioPadraoAmostral(int[] v, double m) {
        int n = v.length;
        if (n < 2) {
            return 0.0; //pq nao faz sentido fazer desvio com menos de 2 numeros
        }
        double somaQuad = 0.0;
        for (int x : v) {
            double diff = x - m;
            somaQuad += diff * diff;
        }
        return Math.sqrt(somaQuad / (n - 1));
    }
}

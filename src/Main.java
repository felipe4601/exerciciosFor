import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Criando variável para tomada de decisão
        int decisao;
        // Criando Scanner entrada
        Scanner entrada = new Scanner(System.in);
        do {
            System.out.println("EXERCÍCIOS LOOP FOR 06/08");
            System.out.println("Qual você deseja fazer?");
            System.out.println("1 - Contagem");
            System.out.println("2 - Tabuada");
            System.out.println("3 - Cálculo de fatorial");
            System.out.println("4 - Encontrando Número Primos");
            System.out.println("5 - Finalizar");
            decisao = entrada.nextInt();
            switch (decisao){
                case 1:
                    System.out.println("CONTADOR DE 1 AO 10");
                    for(int x = 0; x < 10; x++){
                        System.out.println(x+1);
                    }
                    break;
                case 2:
                    System.out.println("TABUADA");
                    System.out.println("Digite qual tabuada você deseja realizar:");
                    int numTabuada = entrada.nextInt();
                    for (int x =0; x < 10; x++){
                        int resultadoTabuada = numTabuada * (x + 1);
                        System.out.println(numTabuada + " x " + (x+1) + " = " + resultadoTabuada);
                    }
                    break;
                case 3:
                    System.out.println("CÁLCULO DE FATORIAL");

                    break;
            }
        }while(decisao!=5);
    }
}
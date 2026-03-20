import java.util.Scanner;

public class TrocaValores {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        int A, B, temp;

        System.out.print("Digite o valor de A: ");
        A = ler.nextInt();

        System.out.print("Digite o valor de B: ");
        B = ler.nextInt();

        temp = A;
        A = B;
        B = temp;

        System.out.println("Valores trocados:");
        System.out.println("A: " + A);
        System.out.println("B: " + B);

    }
}



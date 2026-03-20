import java.util.Scanner;

 import java.util.Scanner;

public class Cedulas {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        int valor, resto;
        int nota100, nota50, nota20, nota10;

        System.out.print("Digite a quantia: ");
        valor = ler.nextInt();

        nota100 = valor / 100;
        resto = valor % 100;

        nota50 = resto / 50;
        resto = resto % 50;

        nota20 = resto / 20;
        resto = resto % 20;

        nota10 = resto / 10;

        System.out.println("Notas de 100:" + nota100);
        System.out.println("Notas de 50: " + nota50);
        System.out.println("Notas de 20: " + nota20);
        System.out.println("Notas de 10: " + nota10);
    }
}

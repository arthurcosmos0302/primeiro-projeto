import java.util.Scanner;

public class Media {
    public static void main(String[]  args) {
        Scanner scanner = new Scanner(System.in);
        double num1, num2;
        double media;
        System.out.print("digite o primeiro nuemro: ");
        num1 = scanner.nextInt();
        System.out.print("digite segudo numero: ");
        num2 = scanner.nextInt();
        media = (num1 + num2)/2;
        System.out.printf("sua media é: " + media);

    }
}
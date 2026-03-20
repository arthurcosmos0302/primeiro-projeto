import java.util.Scanner;

public class Main {

    public static void  main(String[] args){

        Scanner ler = new Scanner(System.in);

        Calculadora calc = new Calculadora();

        System.out.println("informe o valor do numero1");
        calc.numero1 = ler.nextDouble();

        System.out.println("informe o valor do numero2");
        calc.numero2 = ler.nextDouble();

        calc.somar();
        calc.exibirResultado();

    }
}

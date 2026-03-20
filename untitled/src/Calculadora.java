import java.util.Scanner;

public class Calculadora {

    double numero1;
    double numero2;
    double resultado;


    public void somar() {
        resultado = numero1 + numero2;
    }

    public void exibirResultado() {
        System.out.println("Resultado: " + resultado);
    }
}

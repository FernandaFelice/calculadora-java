import java.security.spec.RSAOtherPrimeInfo;
import java.util.Scanner;

public class Calculadora2 {
    public static void main (String[] arg){

        Scanner receber = new Scanner(System.in);
        int opcao;

        do {

            System.out.println("Digite o primeiro número: ");
            double num1 = receber.nextDouble();

            System.out.println("Digite um segundo número: ");
            double num2 = receber.nextDouble();

            System.out.println("Escolha a operação: +, -, *, /");
            char op = receber.next().charAt(0);

            double resultado = 0;

            switch (op) {

                case '+':
                    resultado = somar (num1, num2);
                    System.out.println("Resultado: " + resultado);
                    break;

                case '-':
                    resultado = subtrair(num1, num2);
                    System.out.println("Resultado: " + resultado);
                    break;

                case '*':
                    resultado = multiplicar(num1, num2);
                    System.out.println("Resultado: " + resultado);
                    break;

                case '/':
                    if (num2 != 0) {
                        resultado = dividir (num1, num2);
                        System.out.println("Resultado: " + resultado);
                    }else {
                        System.out.println("Erro: divisão por zero!");
                    }
                    break;
                default:
                    System.out.println("Operação inválida!");
            }
            System.out.println("Deseja fazer outra operação? (Digite 1 para sim, e 0 para não):");
            opcao = receber.nextInt();

            System.out.println();

        }while (opcao ==1);

        receber.close();
        System.out.println("Calculadora encerrada.");

    }
    public static double somar(double a, double b) {
        return a + b;
    }
    public static double subtrair(double a , double b) {
        return a - b;
    }
    public static double multiplicar (double a, double b) {
        return  a * b;
    }
    public static double dividir (double a, double b) {
        return a / b;
    }
}

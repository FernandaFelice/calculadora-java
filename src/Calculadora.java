import java.util.Scanner;

public class Calculadora {
    public static void main (String[] arg) {
        Scanner receber = new Scanner(System.in);

        System.out.println("Digite o primeiro número");
        double num1 = receber.nextDouble();

        System.out.println("Digite um segundo número");
        double num2 = receber.nextDouble();

        System.out.println("Escola uma operação: +, -, *, /");
        char op = receber.next().charAt(0);

        double resultado = 0;

        if (op == '+') {
            resultado = num1 + num2;
        } else if (op == '-') {
            resultado = num1 - num2;
        } else if (op == '*') {
            resultado = num1 * num2;
        } else if (op == '/') {
            if (num2 != 0) {
                resultado = num1 / num2;
            }else {
                System.out.println("Erro: divisão por zero!");
                return;
            }
        } else {
            System.out.println("Operação inválida!");
            return;
        }
        System.out.println("Resultado: " +  resultado);
        receber.close();
    }
}

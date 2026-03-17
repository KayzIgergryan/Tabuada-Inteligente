import java.util.Scanner;

public class TabuadaInteligente {

    public static void main(String[] args) {

        // Criando o Scanner para ler o número digitado pelo usuário
        Scanner scanner = new Scanner(System.in);

        // Pedindo um número ao usuário
        System.out.print("Digite um número inteiro positivo: ");
        int numero = scanner.nextInt();

        // Verificando se o número é válido
        if (numero <= 0) {
            System.out.println("Número inválido. Por favor, digite um número maior que zero.");
        } else {

            // Mostrando a tabuada de 1 até 10
            for (int contador = 1; contador <= 10; contador++) {

                int resultado = numero * contador;

                // Verificando se o resultado é par ou ímpar
                if (resultado % 2 == 0) {
                    System.out.println(numero + " x " + contador + " = " + resultado + " (Par)");
                } else {
                    System.out.println(numero + " x " + contador + " = " + resultado + " (Ímpar)");
                }
            }
        }

        // Fechando o Scanner
        scanner.close();
    }
}

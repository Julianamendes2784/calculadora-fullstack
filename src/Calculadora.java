import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("╔══════════════════════════╗");
        System.out.println("║       CALCULADORA        ║");
        System.out.println("╚══════════════════════════╝");

        while (continuar) {
            System.out.println("\nOperações disponíveis:");
            System.out.println("  1 → Adição       (+)");
            System.out.println("  2 → Subtração    (-)");
            System.out.println("  3 → Multiplicação(×)");
            System.out.println("  4 → Divisão      (÷)");
            System.out.println("  5 → Porcentagem  (%)");
            System.out.println("  0 → Sair");
            System.out.print("\nEscolha uma operação: ");

            int opcao = lerInteiroValido(scanner);

            if (opcao == 0) {
                System.out.println("\nEncerrando a calculadora. Até mais!");
                break;
            }

            if (opcao < 1 || opcao > 5) {
                System.out.println("Opção inválida. Tente novamente.");
                continue;
            }

            System.out.print("Digite o primeiro número: ");
            double num1 = lerDoubleValido(scanner);

            double num2 = 0;
            if (opcao != 5) {
                System.out.print("Digite o segundo número: ");
                num2 = lerDoubleValido(scanner);
            }

            double resultado = calcular(opcao, num1, num2, scanner);

            System.out.println("\n──────────────────────────");
            System.out.println("Resultado: " + formatarNumero(resultado));
            System.out.println("──────────────────────────");

            System.out.print("\nDeseja realizar outro cálculo? (s/n): ");
            String resposta = scanner.next().trim().toLowerCase();
            continuar = resposta.equals("s");
        }

        scanner.close();
    }


    public static double calcular(int opcao, double num1, double num2, Scanner scanner) {
        switch (opcao) {
            case 1:
                System.out.printf("%nOperação: %.2f + %.2f%n", num1, num2);
                return adicao(num1, num2);

            case 2:
                System.out.printf("%nOperação: %.2f - %.2f%n", num1, num2);
                return subtracao(num1, num2);

            case 3:
                System.out.printf("%nOperação: %.2f × %.2f%n", num1, num2);
                return multiplicacao(num1, num2);

            case 4:
                if (num2 == 0) {
                    System.out.println("\nErro: divisão por zero não é permitida.");
                    System.out.print("Digite outro divisor: ");
                    num2 = lerDoubleValido(scanner);
                }
                System.out.printf("%nOperação: %.2f ÷ %.2f%n", num1, num2);
                return divisao(num1, num2);

            case 5:
                System.out.printf("%nOperação: %.2f%%%n", num1);
                return porcentagem(num1);

            default:
                return 0;
        }
    }

    public static double adicao(double a, double b) {
        return a + b;
    }

    public static double subtracao(double a, double b) {
        return a - b;
    }

    public static double multiplicacao(double a, double b) {
        return a * b;
    }

    public static double divisao(double a, double b) {
        return a / b;
    }

    public static double porcentagem(double a) {
        return a / 100;
    }


    public static String formatarNumero(double valor) {
        if (valor == (long) valor) {
            return String.format("%d", (long) valor);
        } else {
            return String.format("%.4f", valor).replaceAll("0+$", "").replaceAll("\\.$", "");
        }
    }

    public static double lerDoubleValido(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Valor inválido. Digite um número: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    public static int lerInteiroValido(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido. Digite um número inteiro: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
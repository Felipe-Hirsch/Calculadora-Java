package calculadoraApp;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Calculadora calculadora = new Calculadora();
		int opção = -1;
		while (true) {
			try {
				System.out.println("\n===== CALCULADORA =====");
				System.out.println("[1] - Soma");
				System.out.println("[2] - Subtração");
				System.out.println("[3] - Multiplicação");
				System.out.println("[4] - Divisão");
				System.out.println("[5] - Potenciação");
				System.out.println("[0] - Sair");
				System.out.print("Escolha uma opção: ");
				opção = sc.nextInt();
        
				if(opção == 0) {
					System.out.println("Encerrando calculadora...");
					System.exit(opção);
				}
				double resultado = 0;
        
				if (opção >= 1 && opção <= 5) {
                    System.out.print("Digite o primeiro número: ");
                    double a = sc.nextDouble();

                    if (opção == 5) {
                        System.out.print("Digite o expoente (inteiro): ");
                        int expoente = sc.nextInt();
                        resultado = calculadora.potenciação(a, expoente);
                    } else {
                        System.out.print("Digite o segundo número: ");
                        double b = sc.nextDouble();

                        switch (opção) {
                            case 1:
                                resultado = calculadora.soma(a, b);
                                break;
                            case 2:
                                resultado = calculadora.subtração(a, b);
                                break;
                            case 3:
                                resultado = calculadora.multiplicação(a, b);
                                break;
                            case 4:
                                resultado = calculadora.divisão(a, b);
                                break;
                        }
                    }

                    System.out.println("Resultado: " + resultado);
                } else {
                    System.out.println("Opção inválida!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite apenas números.");
                sc.nextLine(); 
            } catch (ArithmeticException e) {
                System.out.println("Erro: " + e.getMessage());
            }
		}
    }
}

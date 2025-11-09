import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Digite o primeiro número: ");
            double num1 = scanner.nextDouble();
            
            System.out.print("Digite o segundo número: ");
            double num2 = scanner.nextDouble();
            
            double resultado = num1 / num2;
            System.out.println("Resultado: " + resultado);
            
        } catch (ArithmeticException e) {
            System.out.println("Erro: Divisão por zero não é permitida!");
        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada inválida! Digite apenas números.");
        } finally {
            System.out.println("O programa será finalizado!");
            scanner.close();
        }
    }
}
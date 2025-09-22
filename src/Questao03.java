import java.util.Scanner;

public class Questao03 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int num1 = input.nextInt();

        System.out.println("Digite o segundo número: ");
        int num2 = input.nextInt();

        System.out.println("O Maior entre os números dados foram: " + maiorNumero(num1, num2));

    }
    public static int maiorNumero(int num1, int num2) {
        return Math.max(num1, num2);
    }
}
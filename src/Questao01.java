import java.util.Scanner;

public class Questao01 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int num = input.nextInt();

        System.out.println("O Número é par: " + epar(num));
    }

    public static boolean  epar(int num) {
        return num % 2 == 0;
    }
}
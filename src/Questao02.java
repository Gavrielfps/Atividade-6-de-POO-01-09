import java.util.Scanner;

public class Questao02 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número:");
        int num = input.nextInt();

        System.out.println("O Dobro é: " + dobro(num));
    }

    public static int dobro(int num) {
        return num * 2;
    }
}
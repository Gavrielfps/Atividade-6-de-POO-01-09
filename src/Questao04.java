import java.util.Scanner;

public class Questao04 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int num = input.nextInt();

        System.out.printf("4. Tabuada do" + num + ": ");
        tabuada(num);
    }

    public static void tabuada(int num) {
        System.out.println("Tabuada do " + num + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }
}
import java.util.Scanner;

public class Questao05 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite seu ou um nome qualquer: ");
        String nome = input.next();

        System.out.printf(saudacao(nome));
    }

    public static String saudacao(String nome) {
        return "Olá, " + nome + "!";
    }
}
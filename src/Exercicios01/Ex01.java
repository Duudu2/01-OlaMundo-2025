package Exercicios01;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Entre com um número inteiro: ");
        int num = ler.nextInt();

        int sucessor = num + 1;
        int antecessor = num - 1;
        System.out.println("sucessor de " + num + " é " + sucessor + " e o antecessor é " + antecessor);

    }
}

package Aplication;

import java.util.Scanner;

public class App {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Quantos numeros você vai digitar(mxm 10)?");
		int n = sc.nextInt();
		int numbers = 0;
		int[] list_numbers = new int[n];

		if (n <= 10) {
			for (int i = 0; i < n; i++) {
				sc.nextLine();
				System.out.print("Digite um número:");
				numbers = sc.nextInt();
				list_numbers[i] = numbers;
			}
			System.out.println("NÚMEROS NEGATIVOS:");
			for (int i = 0; i < n; i++) {
				if (list_numbers[i] < 0) {
					System.out.println(list_numbers[i]);
				}

			}

		} else
			System.out.println("NÚMEROS ACIMA DO PERMITIDO");
		sc.close();
	}
}

/*
 * Faça um programa que leia um número inteiro positivo N (máximo = 10) e depois
 * N números inteiros e armazene-os em um vetor. Em seguida, mostrar na tela
 * todos os números negativos lidos.
 */
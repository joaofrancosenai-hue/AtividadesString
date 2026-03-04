package aulasString;

import java.util.Scanner;

public class Atividade04 {

	public static void main(String[] args) {
		String frase;
		Scanner ler = new Scanner(System.in);
		int letra;
		char caracter;

		System.out.println("Escreva algo interessante!");
		frase = ler.nextLine();

		int tamanhodafrase = frase.length();
		
		System.out.println("diga letra que deseja ser exibida: ");
		letra = ler.nextInt(); 
		caracter = frase.charAt(letra);
		
		System.out.println("O tamanho da frase é: " + tamanhodafrase);
		System.out.println("A letra selecionada foi: " + caracter); 

	}
}

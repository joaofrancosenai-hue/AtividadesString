package aulasString;

public class Atividade01 {

	public static void main(String[] args) {
		//variavel = frase 
		String frase = "tedro tescava teixes no tier";

		String corrigir = frase.replaceAll("t", "p");

		System.out.println("Antes: " + frase + " Depois: " + corrigir);
		

	}

}

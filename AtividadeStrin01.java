package aulasString;

public class AtividadeStrin01 {

	public static void main(String[] args) {
		String espacos = "ispaços";
		String corrigir = espacos.replace("i", "e");

		String todosEspacos = "e s p a ç o";
		String tirarespacos = todosEspacos.replaceAll(" ", "");

		System.out.println("Antes: " + espacos + " Depois: " + corrigir);
		System.out.println("Antes: " + todosEspacos + " Depois:" + tirarespacos);

	}

}

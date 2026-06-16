package aula_pratica;

import java.util.Scanner;

public class classificacao_notas {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		
		String nome;
		float nota;
		
		System.out.print("Digite o Nome do Aluno: ");
		nome = leia.next();
		
		System.out.println("Digite a Nota Final: ");
		nota = leia.nextFloat();
		
		if (nota >= 7) {
			System.out.println("Aluno: " + nome + " | Nota: " + nota + " | Situação: Aprovado");
		} else if (nota >= 5 && nota <7) {
			System.out.println("Aluno: " + nome + " | Nota: "+ nota + " | Situação: Recuperação");
		} else {
			System.out.println("Aluno: " + nome + " | Nota: " + nota + "| Situação: Reprovado");
			
			leia.close();
		}
	}

}

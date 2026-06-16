package aula_pratica;

import java.util.Scanner;


public class analise_idade_acesso {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		
		String nome;
		int idade;
		boolean autorizacao;
		
		System.out.print("Digite o nome: ");
		nome = leia.next();
		
		System.out.print("Digite a idade: ");
		idade = leia.nextInt();
		
		System.out.print("Possui Autorização dos Responsáveis? true/false: ");
		autorizacao = leia.nextBoolean();
		
		if(idade >= 18) {
			
			System.out.println("Acesso Liberado para " + nome + ".");
			
		}else if (idade < 18 && autorizacao == true) {
			System.out.println("Acesso Liberado com Autorização para " + nome + ".");
			
		}else {
			System.out.println("Acesso Negado para " + nome + ".");
			
		}
		
leia.close();

	}

}

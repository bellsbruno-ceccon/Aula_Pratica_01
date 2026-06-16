package aula_pratica;

import java.util.Scanner;

public class calculadora_simples {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		
		float numero1, numero2, resultado;
		int operacao;
		
		System.out.print("Digite o Primeiro Número: ");
		numero1 = leia.nextFloat();
		
		System.out.print("Digite o Segundo Número: ");
		numero2 = leia.nextFloat();
		
		System.out.println("Código da operação:");
		System.out.println("1 - Soma");
		System.out.println("2 - Subtração");
		System.out.println("3 - Multiplicação");
		System.out.println("Escola a operação: ");
		operacao = leia.nextInt();
		
		if (operacao == 1) {
			resultado = numero1 + numero2;
			System.out.println("Operação: Soma | Resultado: " + resultado);
			
		} else if (operacao == 2) {
			resultado= numero1 - numero2;
			System.out.println("Operação: Subtração | Resultado: " + resultado);
		} else if (operacao == 3) {
			resultado = numero1 * numero2;
			System.out.println("Operação: Multiplicação | Resulado" + resultado);
			
		} else if (operacao == 4) {
	
	    if (numero2 != 0) {
	    	resultado = numero1 / numero2;
	    	System.out.println("Operação: Divisão | Resultado: " + resultado);
	    } else {
	    	
	    	System.out.println("Erro: Não é Possível Dividir por Zero.");
	    } 
	    
		} else { 
	    	System.out.println("Erro: Código da Operação Inválido.");

	}
	    leia.close();
	    
}
	}




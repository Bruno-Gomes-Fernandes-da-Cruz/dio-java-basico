package edu.bruno.estruturasdefluxo.estruturascondicionais;

public class condicionais 
{
    public static void main(String[] args) {
        // Condicional simples
        double saldo = 50.00;
        double valorRetirado = 20.00;
        if (valorRetirado <= saldo){
            saldo -= valorRetirado;
            System.out.println("O valor de R$" + valorRetirado + " foi retirado do saldo.");
            System.out.println("O saldo restante é de R$" + saldo);
        }
        System.out.println(saldo);

        // Uso de condição ternária
        int media = 7;
        int valorNota = 6;
        String resultado = valorNota >= media ? "Aprovado" : valorNota >= 5 && valorNota < 5 ? "Recuperação" : "Reprovado";
        /* ? = if
           : = else
            : (condição) ? = else if
        */
        

        // Switch Case

		String sigla = "M";

		switch (sigla) {
		case "P":{
			System.out.println("PEQUENO");
			break;
		}
		case "M":{
			System.out.println("MEDIO");
			break;
		}
		case "G":{
			System.out.println("GRANDE");
			break;
		}
		default:
			System.out.println("INDEFINIDO");
		}
			
		// Podemos ver que ela não é tão diferente de um if else, sendo na maioria das vezes algo que é incoveniente de usar.
        // Todavia, existem momentos que é útili utilizá-la:
	
        // Cenário de plano de celular
        // Caso o problema requira muitas repetições de texto o switch case
        // Pode ser usado para utilizar a caracteristíca dele de ativar todos os
        // cases seguintes caso o anterior seja verdadeiro.
        // Exemplo:

        /* Uma operadora tem cinco planos: 
        BASIC: 100 minutos de ligação
        MIDIA: 100 minutos de ligação + Whats e Intagram grátis
        TURBO: 100 minutos de ligação + Whats e Intagram grátis + 5Gb Youtube*/
        char letra = 'B'; // M/B/T
        switch (letra) {
            case 'T': {System.out.println("5Gb Youtbe");}
            case 'M': {System.out.println("Whats e Intagram grátis");}
            case 'B': {System.out.println("100 minutos de ligação");}
        }
        /* A capacidade do switch case de ativar os outros cases após um ser true, sem o break, permite anular a repetição de palavras e textos que ocorre na estrutura if-else. */
    }   
}

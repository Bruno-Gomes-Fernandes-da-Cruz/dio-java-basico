package edu.bruno.aprendendoasintaxejava.anatomiadeclasses;
public class AnatomiaDeClasse1 
{
    // Um hello, worldizinho para começar
    public static void main(String [] args)
        {
            final String br = ("Brasil");
            
            String estado = ("Bahia");
            
            String cidade = ("Feira de Santana");
            int dois = 2;
            int idade = 18;
            boolean verdadeira = true;

            
            System.out.println("Hello, World.");
            System.out.println(br);
            System.out.println(dois);
            System.out.println(idade);
            
            idade = 19;
            
            System.out.println(idade + dois); // Soma de inteiros
            System.out.println(br + ", " + estado + ", " + cidade ); // Concatenação de palavras
            
            String nome = nomeCompleto("Bruno", "Gomes");
            
             System.out.println(nome);

            String edu = "Eduardo";
            String pa = "Pães";

            System.out.println(edu + " " + pa + ", tem a idade de " + idade + " anos.");
        }

    public static String nomeCompleto (String primeiroNome, String segundoNome)
    {
          return primeiroNome + " " + segundoNome;
    }



}

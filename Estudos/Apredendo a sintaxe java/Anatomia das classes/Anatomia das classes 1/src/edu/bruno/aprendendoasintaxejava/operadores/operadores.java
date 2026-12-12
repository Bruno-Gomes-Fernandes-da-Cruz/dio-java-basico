package edu.bruno.aprendendoasintaxejava.operadores;

public class operadores {
    
    public static void main ()
    {
        String concatenacao = 1 + 1 + 1 + "1";
        System.out.println (concatenacao); 

        concatenacao = "1" + 1 + 1 + 1;
        System.out.println (concatenacao);

        concatenacao = "1" + (1 + 1 + 1); // Ele vai fazer primeiro o que tá dentro dos parênteses.
        System.out.println (concatenacao);

        int cinco = 5;
        System.out.println(cinco -= 1);
        System.out.println(++ cinco);
        System.out.println(-- cinco);
        System.out.println(cinco + 10);
        System.out.println(cinco * cinco);

        boolean verdadeiro = true;
        System.out.println(!verdadeiro);        
        System.out.println(verdadeiro);
    
        

        // Operador Ternário: Funciona como se fosse uma IF e ELSE, só que escrita em uma linha só e faz a escolha entre dois valores.
        
        int numero1 = 2;
        int numero2 = 2;
        String resultadostring = numero1 == numero2 ? "Verdadeiro!" : "Falso";
        System.out.println(resultadostring);

        String palavra1 = "Bom dia.";
        String palavra2 = "Bom dia.";
        int resultadoint = palavra1 == palavra2 ? 1 : 0; // 1 = verdade; 0 = falso
        boolean resultadobool = palavra1 == palavra2 ? true : false;
        System.out.println(resultadoint);
        System.out.println(resultadobool);
    
        
        // Operadores lógicos: Os operadores lógicos no Java executam as mesmas funções das que estão no python, a única coisa que muda é a sintaxe, sendo 'and' = '&&'' e 'or' = '||'.
        String nome = "Bruno";
        int numero = 4;

        // Exemplo de && (and)
        String comparacao = numero == 4 && nome.equals("Bruno") ? "Verdadeiro isso!" : "Larp";
        System.out.println(comparacao);

        // Exemplo de ||(or)
        numero = 3;
        String comparacao2 = numero == 4 || nome.equals("Bruno") ? "Um deles ou mais é verdadeiro." : "Larpada séria.";
        System.out.println(comparacao2);




    
    }



    

}

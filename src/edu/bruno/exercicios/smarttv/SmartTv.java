package edu.bruno.exercicios.smarttv;
import java.util.Scanner;

// Vamos criar um exemplo de uma classe para representar uma SmartTV onde:
// 1.Ela tenha as características: ligada (boolean), canal (int) e volume (int)
// 2.Nossa TV poderá ligar e desligar e assim mudar o estado ligada [V]
// 3.Nossa TV aumentará e diminuirá o volume sempre em +1 ou -1 [V]
// 4.Nossa TV poderá mudar de canal de 1 em 1 ou definindo o número correspondente

public class SmartTv 
{
    static boolean ligada = false;
    static int canal = 1;
    static int volume = 1;
    static Scanner teclado = new Scanner(System.in);
    static int opcao = 0;
    public static void main(String[] args) 
    
    {
        while (true)
            {  
            System.out.println("----STATUS DA TV----");
            System.out.println("Digite um dos números abaixo para realizar a ação:");
            System.out.println("1. Ligar/Desligar TV");
            System.out.println("2. Aumentar volume.");
            System.out.println("3. Diminuir volume.");
            System.out.println("4. Mover para canal superior.");
            System.out.println("5. Mover para canal inferior.");
            System.out.println("6. Inserir o canal de escolha.");
            System.out.println("7. Sair do sistema.");
            
            Scanner teclado = new Scanner(System.in);
            System.out.println("Digite a sua opção");
            opcao = teclado.nextInt();

            
            if (opcao == 1) 
            {
                ligadoDesligado();
            }
            else if (opcao == 2)
            {
                aumentarVolume();
            }
            else if (opcao == 3)
            {
                diminuirVolume();
            }
            else if (opcao == 4)
            {
                mudarCanalSuperior();
            }
            else if (opcao == 5)
            {
                mudarCanalInferior();
            }
            else if (opcao == 6)
            {
                mudarCanalDefinacao();
            }
        }
    }

    public static void ligadoDesligado ()
    {
        ligada = !ligada;
        if (ligada == true)
        {
            System.out.println("A SmartTV está ligada.");
        
        }
            else if (ligada == false)
            {
                System.out.println("A SmartTV está desligada.");
            }
    }


    public static void aumentarVolume ()
    {
        ++volume;
        System.out.println("Volume atual é o: " + volume);
    }

    public static void diminuirVolume ()
    {
        --volume;
        System.out.println("Volume atual é o: " + volume);
    }


    public static void mudarCanalSuperior ()
    {
        ++canal;
         System.out.println("Canal atual é o: " + canal);
    }
    
    public static void mudarCanalInferior ()
    {
        --canal;
         System.out.println("Canal atual é o: " + canal);
    }

    public static void mudarCanalDefinacao ()
    {   
        System.out.println("Escolha o número do canal:");
        canal = teclado.nextInt();
        System.out.println("Canal atual é o: " + canal);
    }

}

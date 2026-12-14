package edu.bruno.aprendendoasintaxejava.tagsejavadoc;
import java.util.Scanner;
/**
 * <h2>Treino de Tags e Java Doc</h2>
 * <p>Esse é um arquivo de treino de Tags e Java Doc, sendo a estrutura abaixo que é bazicamente uma SmartTv, a qual foi copiada de uma atividade anterior que eu fiz.</p>
 * @author Bruno Gomes Fernandes da Cruz
 * @version 1.0
 * @since 13/12/2026
 */

public class JavaDocETags {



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



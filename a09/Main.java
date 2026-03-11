package a09;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        
        
        Bombilla b1 = new Bombilla(true);
        Bombilla b2 = new Bombilla(false);
        Bombilla b3 = new Bombilla(true);
        Bombilla b4 = new Bombilla(true);
        Bombilla b5 = new Bombilla(false);
        
        do{
            System.out.println("Diga que opciones quiere realizar a continuacion: ");
            System.out.println("Opcion 0: Salir");
            System.out.println("Opcion 1: Encender Bombilla");
            System.out.println("Opcion 2: Apagar Bombilla");
            System.out.println("Opcion 3: Encender General");
            System.out.println("Opcion 4: Apagar General"); 
            System.out.println("Opcion 5: Mostrar Estado Bombilla");
            System.out.println("Opcion 6: Mostrar Estado del Interruptor General");
            
            opcion = Integer.parseInt(sc.nextLine());
            switch (opcion){
                case 0 ->
                    System.out.println("Chao");
                case 1 ->{
                    b2.encenderBombilla();
                    b5.encenderBombilla();
                }
                case 2 ->{
                    b1.apagarBombilla();
                    b3.apagarBombilla();
                    b4.apagarBombilla();
                }
                case 3 ->
                    b1.encenderGeneral();
                case 4->
                    b1.apagarGeneral();
                case 5 ->{
                    System.out.println("B1 " + b1.getEstadoBombilla());
                    System.out.println("B2 " + b2.getEstadoBombilla());
                    System.out.println("B3 " + b3.getEstadoBombilla());
                    System.out.println("B4 " + b4.getEstadoBombilla());
                    System.out.println("B5 " + b5.getEstadoBombilla());
                }
                case 6 ->
                    System.out.println("Interruptor general on: " + b1.getEstadoGeneral());
            }
        } while (opcion != 0);
    }
}
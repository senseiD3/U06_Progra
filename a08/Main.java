package a08;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        
        Controlador  frecuencia = new Controlador();
        
        System.out.println("Dame una frecuencia: ");
        double fre = sc.nextDouble();
        
        Controlador frecuencia2 = new Controlador (fre);
        
        do{
            System.out.println("Diga que opciones quiere realizar a continuacion: ");
            System.out.println("Opcion 0: Salir");
            System.out.println("Opcion 1: Subir");
            System.out.println("Opcion 2: Bajar");   
            System.out.println("Opcion 3: Mostrar frecuencia sintonizada");
            
            opcion = Integer.parseInt(sc.nextLine());
            switch (opcion){
                case 0 ->
                    System.out.println("Chao");
                case 1 ->
                    frecuencia.up();
                case 2 ->
                    frecuencia.down();
                case 3 ->
                    System.out.println(frecuencia.getcomprobarRango());
            }
        } while (opcion != 0);
    }
}

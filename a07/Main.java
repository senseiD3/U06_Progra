package a07;

import java.util.Scanner;

public class Main {
    static public void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        String inicio;
        String fin;
        
        Texto texto = new Texto (sc.nextLine());
        
        do{
            System.out.println("Diga que opciones quiere realizar a continuacion: ");
            System.out.println("Opcion 0: Salir");
            System.out.println("Opcion 1: Optener Fecha de Creacion");
            System.out.println("Opcion 2: Añadir un inicio a la cadena");   
            System.out.println("Opcion 3: Añadir un final a la cadena");
            System.out.println("Opcion 4: Saber cuantas vocales hay");
            System.out.println("Opcion 5: Mostrar informacion de cada texto");
            
            opcion = Integer.parseInt(sc.nextLine());
            switch (opcion){
                case 0 ->
                    System.out.println("Chao");
                case 1 ->
                    System.out.println(texto.getFecha());
                case 2 ->{
                    inicio = sc.nextLine();
                    texto.addPrincipio(inicio);
                }
                case 3 ->{
                    fin = sc.nextLine();
                    texto.addFinal(fin);
                }
                case 4 ->
                    texto.numVocales();
                case 5 ->
                    texto.mostrar();
            }
        } while (opcion != 0);
        
        System.out.println(texto.getTexto());
    }
}
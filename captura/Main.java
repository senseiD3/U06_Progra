package captura;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        System.out.println("EMPIEZA LA CAPTURA!!!");
        pokemon ();
    }
    
    static void pokemon(){
        Scanner sc = new Scanner(System.in);
        int cual = 0;
        int vidaActual = 0;
        
        System.out.println("A quien quieres capturar: Wooper 1, Kyogre 2");
        cual = sc.nextInt();
        
        if (cual == 1){
            System.out.println("A cuanta vida esta Wooper: ");
            vidaActual = sc.nextInt();
            
            Operaciones wooper = new Operaciones("Wooper", vidaActual, 55, 255, estado(), pokeball()); //nvl 50
            
            System.out.println("Capturando...");
            System.out.println("Se captura: " + wooper.captura());
        }
        
        if (cual == 2){
            System.out.println("A cuanta vida esta Kyogre: ");
            vidaActual = sc.nextInt();
            
            Operaciones kyogre = new Operaciones("Kyogre", vidaActual, 100, 3,estado(), pokeball()); //nvl 50
            
            System.out.println("Capturando...");
            System.out.println("Se captura: " + kyogre.captura());
        }
    }
    
    static int estado(){
        Scanner sc = new Scanner(System.in);
        int est = 0;
        
        System.out.println("Tiene algun estado: ");
        System.out.println("Nada: 0");
        System.out.println("Paralizado, Envenenado o Quemado: 1");
        System.out.println("Dormido o Congelado: 2");
        est = sc.nextInt();
        
        return est;
    }
    
    static int pokeball(){
        Scanner sc = new Scanner(System.in);
        int ball = 0;
        
        System.out.println("Que pokeball vas a usar: ");
        System.out.println("Pokeball: 0");
        System.out.println("Superball: 1");
        System.out.println("Ultraball: 2");
        ball = sc.nextInt();
        
        return ball;
    }
}
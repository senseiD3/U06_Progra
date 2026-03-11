package a03;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese su DNI y su nombre si no tiene una cuenta: ");
        
        CuentaCorriente cc1 = new CuentaCorriente(/*dni*/sc.nextLine(), /*nombre*/sc.nextLine());
        
        System.out.println(cc1.dni);
        System.out.println(cc1.nombre);
        //System.out.println(cc1.saldo);
        /*El atributo es privado*/
        
        //cc1.Informacion();
        /*Si llamo a saldo desde este método, si que puedo leerlo*/
    }
}

package a04;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        boolean respuesta = false;
        
        System.out.println("Ingrese su DNI y su nombre si no tiene una cuenta: ");
        
        CuentaCorriente cc1 = new CuentaCorriente(/*dni*/"12345678A", /*saldo*/ 20.5, /*nombre*/"pepe");
        CuentaCorriente cc2 = new CuentaCorriente(/*nombre*/ "juan", /*saldo*/ 21.4, /*nombre*/"juan");
        
        cc1.Informacion();
        cc2.Informacion();
        
        System.out.println("Quieres ver el nombre del banco al que pertenecen los clientes y modificarlo: ");
        
        if (sc.nextLine() == "si"){
            System.out.println("Cuenta actual: ");
            System.out.println("--CC1--" + cc1.getBanco());
            System.out.println("--CC2--" + cc2.getBanco());
            
            System.out.println("A cual quieres cambiar: ");
            CuentaCorriente.setBanco(sc.nextLine());
            
            System.out.println("Cambiado a: ");
            System.out.println("--CC1--" + cc1.getBanco());
            System.out.println("--CC2--" + cc2.getBanco());
        }
    }
}

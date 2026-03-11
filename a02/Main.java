package a02;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Ingrese su DNI y su nombre si no tiene una cuenta: ");
        
        CuentaCorriente cc1 = new CuentaCorriente(/*nombre*/"pepe", /*dni*/ "123546", /*saldo*/20.5);
        CuentaCorriente cc2 = new CuentaCorriente(/*nombre*/ "juan");
        
        cc1.Informacion();
        cc2.Informacion();
    }
}

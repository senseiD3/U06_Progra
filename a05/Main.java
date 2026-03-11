package a05;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);

        Gestor g1 = new Gestor(/*nombre*/"paco", /*telefono*/123456789, /*importeMax*/ 20);
        
        System.out.println("Ingrese su DNI y su nombre si no tiene una cuenta: ");
        
        CuentaCorriente cc1 = new CuentaCorriente(/*nombre*/"pepe", /*dni*/ "123546", /*saldo*/20.5, g1);
        CuentaCorriente cc2 = new CuentaCorriente(/*nombre*/ "juan");
        
        System.out.println("Informacion de las cuentas");
        cc1.Informacion();
        cc2.Informacion();
        
        System.out.println("Informacion del gestor");
        g1.InformacionGestor();
    }
}

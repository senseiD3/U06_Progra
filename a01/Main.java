package a01;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese su DNI y su nombre si no tiene una cuenta: ");
        
        CuentaCorriente cc1 = new CuentaCorriente(/*dni*/sc.nextLine(), /*nombre*/sc.nextLine());
        
        System.out.println("Cuanto quiere ingresar: ");
        cc1.IngresarDinero(/*saldo*/sc.nextDouble());
        
        System.out.println("Cuanto quiere retirar: ");
        cc1.RetirarDinero(/*saldo*/sc.nextDouble());
        
        cc1.Informacion();
    }
}

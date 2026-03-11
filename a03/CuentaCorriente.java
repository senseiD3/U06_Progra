package a03;

import java.util.Scanner;

public class CuentaCorriente {
    Scanner sc = new Scanner (System.in);
    String dni;
    public String nombre;
    private double saldo;
    
    CuentaCorriente (String dni, String nombre){
        this.dni = dni;
        this.nombre = nombre;
        saldo = 0;
    }
    
    void Informacion(){
        System.out.println("DNI de la cuenta: " + dni);
        System.out.println("Nombre de la cuenta: " + nombre);
        System.out.println("Saldo de la cuenta: " + saldo);
    }
}

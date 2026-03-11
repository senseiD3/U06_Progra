package a01;

import java.util.Scanner;

public class CuentaCorriente {
    Scanner sc = new Scanner (System.in);
    String dni;
    String nombre;
    double saldo;
    
    CuentaCorriente (String dni, String nombre){
        this.dni = dni;
        this.nombre = nombre;
        saldo = 0;
    }
    
    void IngresarDinero (double ingreso){
        saldo += ingreso;
    }
    
    void RetirarDinero (double retiro){
        saldo -= retiro;
    }
    
    void Informacion(){
        System.out.println("DNI de la cuenta: " + dni);
        System.out.println("Nombre de la cuenta: " + nombre);
        System.out.println("Saldo de la cuenta: " + saldo);
    }
}

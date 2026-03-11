package a05;

public class CuentaCorriente {
    String dni;
    String nombre;
    double saldo;
    Gestor gestor;
    
    CuentaCorriente(String nombre, String dni, double saldo, Gestor gestor){
        this.nombre = nombre;
        this.dni = dni;
        this.saldo = saldo;
        this.gestor = gestor;
    }
    
    CuentaCorriente (String nombre){
        this.nombre = nombre;
    }
   
    
    void Informacion(){
        System.out.println("DNI de la cuenta: " + dni);
        System.out.println("Nombre de la cuenta: " + nombre);
        System.out.println("Saldo de la cuenta: " + saldo);
    }
}
package a02;

public class CuentaCorriente {
    String dni;
    String nombre;
    double saldo;
    
    CuentaCorriente(String nombre, String dni, double saldo){
        this.nombre = nombre;
        this.dni = dni;
        this.saldo = saldo;
    }
    
    CuentaCorriente (String nombre){
        this(nombre, "123456", 0.0);
    }
   
    
    void Informacion(){
        System.out.println("DNI de la cuenta: " + dni);
        System.out.println("Nombre de la cuenta: " + nombre);
        System.out.println("Saldo de la cuenta: " + saldo);
    }
}

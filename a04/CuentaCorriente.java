package a04;

public class CuentaCorriente {
    String dni;
    String nombre;
    double saldo;
    static String banco = "Santander";
    
    
    String getBanco(){
        return banco;
    }
    
    static void setBanco(String banco){
        CuentaCorriente.banco = banco;
    }
    
    CuentaCorriente(String dni, double saldo, String nombre){
        this.nombre = nombre;
        this.dni = dni;
        this.saldo = saldo;
    }
    
    void Informacion(){
        System.out.println("DNI de la cuenta: " + dni);
        System.out.println("Nombre de la cuenta: " + nombre);
        System.out.println("Saldo de la cuenta: " + saldo);
    }
}

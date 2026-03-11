package a10.Personal;

public class Mecanicos {
    private String nombre;
    private static int telefono; //telefono unico de emergencia
    private String especialidad; //frenos, hidráulica, electricidad o motor
    
    Mecanicos(String nombre, int telefono, String especialidad){
        this.nombre = nombre;
        this.telefono = telefono;
        this.especialidad = especialidad; //habra que ponerlo de otra forma
    }
}

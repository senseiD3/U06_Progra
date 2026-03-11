package a05;

public class Gestor {
    public String nombre;
    final int telefono;
    int importeMax;
    
    Gestor (String nombre, int telefono, int importeMax){
        this.nombre = nombre;
        this.telefono = telefono;
        this.importeMax = importeMax;
    }
    
    String getGestorNombre(){
        return nombre;
    }
    
    int getGestorTelefono(){
        return telefono;
    }
    
    int getGestorImporte(){
        return importeMax;
    }
    
    void InformacionGestor(){
        System.out.println(getGestorNombre());
        System.out.println(getGestorTelefono());
        System.out.println(getGestorImporte());
    }
}

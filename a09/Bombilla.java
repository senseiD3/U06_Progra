package a09;

public class Bombilla {
    private boolean estadoBombilla;
    static boolean estadoGeneral;
    
    Bombilla(boolean estado){
        this.estadoBombilla = estado;
        estadoGeneral = true;
    }
    
    boolean getEstadoBombilla(){
        if (estadoGeneral != true){
            System.out.println("Interruptor general apagado");
        }
        return estadoBombilla;
    }
    
    boolean getEstadoGeneral(){
        return estadoGeneral;
    }
    
    void apagarGeneral(){
        if (estadoGeneral != false){
            estadoGeneral = false;
        } else{
            System.out.println("Ya esta apagado");
        }
    }
    
    void encenderGeneral(){
        if (estadoGeneral != true){
            estadoGeneral = true;
        } else{
            System.out.println("Ya esta encendido");
        }
    }
    
    void apagarBombilla(){
        if (estadoBombilla != false){
            estadoBombilla = false;
        } else{
            System.out.println("Ya esta apagada");
        }
    }
    
    void encenderBombilla(){
        if (estadoBombilla != true){
            if (estadoGeneral != true){
                System.out.println("El interruptor general esta apagado, enciendelo para dar corriente");
                estadoBombilla = true;
            }
            estadoBombilla = true;
        } else{
            System.out.println("Ya esta encendida");
        }
    }
}
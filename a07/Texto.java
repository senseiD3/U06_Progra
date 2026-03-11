package a07;

import java.time.LocalDate; /*fecha*/
import java.time.LocalDateTime; /*fecha y hora*/

public class Texto {
    private String texto;
    private LocalDate fecha;
    private LocalDateTime hora;
    private String principioTexto;
    private String finalTexto;
    private final int longMax = 30;
    
    Texto(String texto){
        if(texto.length() < longMax){
            this.texto = texto;
        } else {
            System.out.println("Demasiado largo");
            this.texto = "";
        }
        this.fecha = LocalDate.now();
    }
    
    LocalDate getFecha(){
        return fecha;
    }
    
    LocalDateTime getHora(){
        return hora;
    }
    
    String getTexto(){
        return texto;
    }
    
    void addPrincipio(String principioTexto){
        if ((principioTexto + this.texto).length() < 30){
            this.texto = principioTexto + " " + this.texto;
            this.fecha = LocalDate.now();
            this.hora = LocalDateTime.now();
        } else {
            System.out.println("Supera el límite");
        }
    }
    
    void addFinal(String finalTexto){
        if ((finalTexto + this.texto).length() < 30){
            this.texto = this.texto + " " + finalTexto;
            this.fecha = LocalDate.now();
            this.hora = LocalDateTime.now();
        } else {
            System.out.println("Supera el límite");
        }
    }
    
    boolean esVocal (char letra){
        boolean resultado = false;

        if (letra == 'a' || letra == 'A'){
            resultado = true;
        } else{
            if (letra == 'i' || letra == 'I'){
                resultado = true;
            } else{
                if (letra == 'u' || letra == 'U'){
                    resultado = true;
                } else{
                    if (letra == 'e' || letra == 'E'){
                        resultado = true;
                    } else {
                        if (letra == 'o' || letra == 'O'){
                            resultado = true;
                        }
                    }
                }
            }
        }
        
        return resultado;
    }
    
    void numVocales(){
        int total = 0;
        char tex[] = texto.toCharArray();
        
        for (int cont = 0; cont < tex.length; ++cont){
            if (esVocal(tex[cont]) == true){
                ++total;
            }
        }
        
        System.out.println("Hay un total de " + total + " vocales");
    }
    
    void mostrar(){
        System.out.println(getTexto());
        System.out.println(getFecha());
        System.out.println(getHora());
        numVocales();
    }
}
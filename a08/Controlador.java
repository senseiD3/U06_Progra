package a08;

public class Controlador {
    double salto = 0.5;
    final double rangoMin = 80.0;
    final double rangoMax = 108.0;
    double frecuencia;
    
    Controlador(){
        frecuencia = rangoMin;
    }
    
    Controlador(double frecuencia){
        if (frecuencia >= rangoMin && frecuencia <= rangoMax){
            this.frecuencia = frecuencia;
        } else{
            this.frecuencia = rangoMin;
        }
    }
    
    double getcomprobarRango(){
        return frecuencia;
    }
    
    void up(){
        if (frecuencia + salto < rangoMax){
            frecuencia += salto;
        } else {
            frecuencia = rangoMin;
        }
    }
    
    void down(){
        if (frecuencia - salto > rangoMin){
            frecuencia -= salto;
        } else {
            frecuencia = rangoMax;
        }
    }
}
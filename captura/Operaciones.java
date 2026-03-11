package captura;

/*Para capturar a un pokemon se necesita saber la vida que tiene ahora,
la vida total, su ratio de captura (cada pokemon tiene el suyo), si está
afectado por algún estado y la pokeball con la que se quiere capturar.
Tanto el estado como la pokeball influyen según el tipo que sean.*/

public class Operaciones {
    int psActual;
    int psMax;
    double ball;
    double estado;
    int ratio;
    
    Operaciones(String nombre, int psActual, int psMax, int ratio, int est, int ball){
        this.psActual = psActual;
        this.psMax = psMax;
        this.ratio = ratio;
        this.estado = estado(est);
        this.ball = cualPokeball(ball);
    }
    
    double estado(int est){
        double resultado = 0.0;
        
        //no tiene ningun estado 1.0
        if (est == 0){
            resultado = 1.0;
        }
        //paralizado, envenenado y quemado +0.5
        if (est == 1){
            resultado = 1.5;
        }
        //dormido y congelado +1.0
        if (est == 2){
            resultado = 2.0;
        }
        
        return resultado;
    }
    
    double cualPokeball(int ball){
        double resultado = 0.0;
        
        //pokeball normal 1.0
        if (ball == 0){
            resultado = 1.0;
        }
        //superball +0.5
        if (ball == 1){
            resultado = 1.5;
        }
        //ultraball +1.0
        if (ball == 2){
            resultado = 2.0;
        }
        
        return resultado;
    }
    
    boolean captura(){
        double operacion;
        double probabilidad;
        
        operacion = (((3*psMax - 2*psActual) * ratio * ball * estado) / (3*psMax));
        probabilidad = operacion / 255.0;

        return Math.random() < probabilidad;
        /*Genera un numero aleatrio entre 0.0 y 1.0
        Esto traducido es 0.3 = 30%
        Si este numero es menor a la probabilidad se captura*/
    }
}
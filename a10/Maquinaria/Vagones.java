package a10.Maquinaria;

public class Vagones {
    private int id;
    private double cargaMax; //en kg
    private double cargaAct;
    private String tipoMerc;
    
    public Vagones (int id, double cargaMax, double cargaAct, String tipoMerc){
        this.id = id;
        this.cargaMax = cargaMax;
        this.cargaAct = cargaAct;
        this.tipoMerc = tipoMerc;
    }
}
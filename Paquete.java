public class Paquete {
    private String codigo;
    private double pesoKg;
    private int distanciaKm;
    private boolean urgente;

    public Paquete(String codigo, double pesoKg, int distanciaKm, boolean urgente){
        this.codigo = codigo;
        this.pesoKg = pesoKg;
        this.distanciaKm = distanciaKm;
        this.urgente = false;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public int getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(int distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public boolean isUrgente() {
        return urgente;
    }

    public void setUrgente(boolean urgente) {
        this.urgente = urgente;
    }

    public String obtenereTipoEnvio(){
        String distancia = "";
        if (distanciaKm < 50) {
            distancia = "Local";
        }
        if (distanciaKm >= 50 && distanciaKm <=200) {
            distancia = "Provincial";
        }
        if (distanciaKm > 200) {
            distancia = "Nacional";
        }
        return distancia;
    }

    public double calcularCoste(){
        double costeBase = 2.50;
        double costePorKg = 1.20 * pesoKg;
        int tramosdistancia = distanciaKm / 100;
        double costePor100Km = 0.50 * tramosdistancia;
        double costeTotal = costeBase + costePorKg + costePor100Km;
        if (urgente) {
            costeTotal = costeTotal + (costeTotal * 0.25);
        }
        return costeTotal;
    }

    @Override
    public String toString() {
        return "Paquete [codigo=" + codigo + ", pesoKg=" + pesoKg + ", distanciaKm=" + distanciaKm + ", urgente="
                + urgente +", " + "Coste total=" + calcularCoste() + "]";
    }
    
}

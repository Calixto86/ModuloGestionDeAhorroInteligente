public class MetaAhorro {
    private String nombre;
    private float objetivo;
    private float montoAhorrado;
    private float porcentajeAhorro;

    public MetaAhorro(String nombre, float objetivo, float porcentajeAhorro){
        this.nombre = nombre;
        this.objetivo = objetivo;
        this.porcentajeAhorro = porcentajeAhorro;
        this.montoAhorrado = 0;
    }

    public void agregarAhorro(float monto){
        this.montoAhorrado += monto;
    }

    public float getMontoAhorrado(){
        return montoAhorrado;
    }

    public String getNombre(){
        return nombre;
    }

    public float getPorcentajeAhorro(){
        return porcentajeAhorro;
    }

    public float getObjetivo(){
        return objetivo;
    }

    public boolean objetivoAlcanzado(){
        return montoAhorrado >= objetivo;
    }
}

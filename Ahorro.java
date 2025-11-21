public class Ahorro {
    private float montoTotal;

    public Ahorro() {
        this.montoTotal = 0;
    }

    public void agregarAhorro(float monto) {
        montoTotal += monto;
    }

    public float getMontoTotal() {
        return montoTotal;
    }
}

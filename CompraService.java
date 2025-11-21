public interface CompraService {
    float registrarCompra(String producto, float monto);
}


class CompraDescuentoService implements CompraService {
    @Override
    public float registrarCompra(String producto, float monto) {
        // otra forma de calcular el ahorro
        return monto * 0.05f;
    }
}


class CompraRedondeoService implements CompraService {

    @Override
    public float registrarCompra(String producto, float monto) {
        float montoRedondeado = (float) Math.ceil(monto);
        float diferencia = recortarDecimales(montoRedondeado - monto, 1);
        System.out.println("Compra: " + producto + " | Monto: " + monto + " | Ahorro generado: " + diferencia);
        return diferencia;
    }

    private float recortarDecimales(float valor, int decimales) {
        float factor = (float) Math.pow(10, decimales);
        return (float) Math.floor(valor * factor) / factor;
    }
}

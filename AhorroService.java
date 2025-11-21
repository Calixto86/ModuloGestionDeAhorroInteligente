public class AhorroService {
    private final CompraService compraService;

    public AhorroService(CompraService compraService) {
        this.compraService = compraService;
    }

    public void procesarCompra(Usuario usuario, String producto, float monto) {
        float diferencia = compraService.registrarCompra(producto, monto);

        usuario.getAhorro().agregarAhorro(diferencia);

        for (MetaAhorro meta : usuario.getMetas()) {
            meta.agregarAhorro(diferencia * meta.getPorcentajeAhorro());
        }
    }
}

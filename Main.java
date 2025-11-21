import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Ahorro ahorro = new Ahorro();
        List<MetaAhorro> metas = new ArrayList<>();

        JOptionPane.showMessageDialog(null, "Bienvenido al sistema de ahorro inteligente");

        String nombre = JOptionPane.showInputDialog("Ingrese su nombre:");
        int cantidadMetas = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántas metas de ahorro desea crear?"));

        for (int i = 0; i < cantidadMetas; i++) {
            String metaNombre = JOptionPane.showInputDialog("Nombre de la meta " + (i + 1) + ":");
            float objetivo = Float
                    .parseFloat(JOptionPane.showInputDialog("Objetivo de ahorro para '" + metaNombre + "':"));
            float porcentaje = Float.parseFloat(
                    JOptionPane.showInputDialog("Porcentaje del ahorro asignado a esta meta (ej: 0.5 para 50%):"));
            metas.add(new MetaAhorro(metaNombre, objetivo, porcentaje));
        }

        Usuario usuario = new Usuario(nombre, ahorro, metas);
        CompraService compraService = new CompraRedondeoService();
        AhorroService ahorroService = new AhorroService(compraService);

        JOptionPane.showMessageDialog(null, "Metas creadas con éxito. ¡Comencemos a registrar compras!");

        int continuar = JOptionPane.YES_OPTION;

        while (continuar == JOptionPane.YES_OPTION) {
            String producto = JOptionPane.showInputDialog("Ingrese el producto comprado:");
            float monto = Float.parseFloat(JOptionPane.showInputDialog("Ingrese el monto de la compra:"));

            ahorroService.procesarCompra(usuario, producto, monto);

            StringBuilder resumen = new StringBuilder();
            resumen.append("💰 Ahorro total: ").append(usuario.getAhorro().getMontoTotal()).append("\n\n");

            for (MetaAhorro meta : usuario.getMetas()) {
                resumen.append("🎯 ").append(meta.getNombre())
                        .append(" → Ahorro: ").append(meta.getMontoAhorrado())
                        .append(" / Objetivo: ").append(meta.getObjetivo())
                        .append(meta.objetivoAlcanzado() ? " ✅" : " ⏳")
                        .append("\n");
            }

            JOptionPane.showMessageDialog(null, resumen.toString());

            continuar = JOptionPane.showConfirmDialog(null, "¿Desea registrar otra compra?", "Continuar",
                    JOptionPane.YES_NO_OPTION);
        }

        JOptionPane.showMessageDialog(null, " Gracias por usar el sistema, " + usuario.getNombre() +
                "\nAhorro final: " + usuario.getAhorro().getMontoTotal());
    }
}

import java.util.List;

public class Usuario {
    private String nombre;
    private Ahorro ahorro;
    private List<MetaAhorro> metas;

    public Usuario(String nombre, Ahorro ahorro, List<MetaAhorro> metas) {
        this.nombre = nombre;
        this.ahorro = ahorro;
        this.metas = metas;
    }

    public String getNombre() {
        return nombre;
    }

    public Ahorro getAhorro() {
        return ahorro;
    }

    public List<MetaAhorro> getMetas() {
        return metas;
    }

    public void agregarMeta(MetaAhorro meta) {
        this.metas.add(meta);
    }
}

public class Medicion {
    public String tipo;
    public double valor;
    public String unidad;

    public Medicion(String tipo, double valor, String unidad) {
        this.tipo = tipo;
        this.valor = valor;
        this.unidad = unidad;
    }

    @Override
    public String toString() {
        return "Medicion{" +
                "tipo='" + tipo + '\'' +
                ", valor=" + valor +
                ", unidad='" + unidad + '\'' +
                '}';
    }

}

import java.util.Map;

public class Accion {
    private String tipo;
    private Map<String, Object> parametros;

    public Accion(String tipo, Map<String, Object> parametros) {
        this.tipo = tipo;
        this.parametros = parametros;
    }

    public String getTipo() {
        return tipo;
    }
    public Map<String, Object> getParametros() {
        return parametros;
    }

    @Override
    public String toString() {
        return "Accion{" +
                "tipo='" + tipo + '\'' +
                ", parametros=" + parametros +
                '}';
    }   
}
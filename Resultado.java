public class Resultado {
    public boolean exito;
    public String mensaje;
    public Object datos;
    public Resultado(boolean exito, String mensaje, Object datos) {
        this.exito = exito;
        this.mensaje = mensaje;
        this.datos = datos;
    }

    @Override
    public String toString() {
        return "Resultado{" +
                "exito=" + exito +
                ", mensaje='" + mensaje + '\'' +
                ", datos=" + datos +
                '}';
    }

    public boolean isExito() {
        return exito;
    }
    
    public String getMensaje() {
        return mensaje;
    }
}

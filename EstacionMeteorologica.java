public class EstacionMeteorologica extends Dispositivo implements Medible, Registrable {
    
    public EstacionMeteorologica(int id, String nombre, String fabricante, double consumoW) {
        super("EstacionMeteorologica", id, fabricante, consumoW);
    }   
    @Override
    public Medicion medir() {
        return new Medicion("Temperatura", Math.random() * 40, "°C");
    }

    @Override
    public void registrarEvento(String evento) {
    }
    
}

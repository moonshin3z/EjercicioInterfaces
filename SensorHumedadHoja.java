public class SensorHumedadHoja extends Dispositivo implements Medible, Registrable, Accionable {
    public SensorHumedadHoja(int id, String nombre, String fabricante, double consumoW) {
        super("SensorHumedadHoja", id, fabricante, consumoW);
    }

    @Override
    public Medicion medir() {
        return new Medicion("HumedadHoja", Math.random() * 100, "%");
    }

    @Override
    public void registrarEvento(String evento) {
        System.out.println("Evento registrado en SensorHumedadHoja: " + evento);
    }

    @Override
    public void ejecutarAccion() {
        System.out.println("Accion ejecutada por SensorHumedadHoja: Activando riego foliar.");
    }
    
}

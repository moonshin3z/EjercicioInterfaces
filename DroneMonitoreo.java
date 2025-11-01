public class DroneMonitoreo extends Dispositivo implements Medible, Accionable, Registrable {
    public DroneMonitoreo(int id, String nombre, String fabricante, double consumoW) {
        super("DroneMonitoreo", id, fabricante, consumoW);
    }
    @Override
    public Medicion medir() {
        return new Medicion("CalidadAire", Math.random() * 500, "AQI");
    }

    @Override
    public void ejecutarAccion() {
        System.out.println("Accion ejecutada por DroneMonitoreo: Desplegando sensores aéreos.");
    }

    @Override
    public void registrarEvento(String evento) {
        System.out.println("Evento registrado en DroneMonitoreo: " + evento);
    }
    
}

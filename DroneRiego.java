public class DroneRiego extends Dispositivo implements Accionable, Registrable {
    
    public DroneRiego(int id, String nombre, String fabricante, double consumoW) {
        super("DroneRiego", id, fabricante, consumoW);
    }
    @Override
    public void ejecutarAccion() {
        System.out.println("El drone de riego está regando los cultivos.");
    }
    
    @Override
    public void registrarEvento(String evento) {
        System.out.println("Evento registrado en DroneRiego: " + evento);
    }
}

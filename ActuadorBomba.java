public class ActuadorBomba extends Dispositivo implements Accionable, Medible {

    public ActuadorBomba(int id, String nombre, String fabricante, double consumoW) {
        super("ActuadorBomba", id, fabricante, consumoW);
    }
    @Override
    public void ejecutarAccion() {
        System.out.println("La bomba de agua está activada.");
    }
    @Override
    public Medicion medir() {
        return new Medicion("PresionAgua", Math.random() * 100, "psi");
    }
    
}

public class ValvulaRiego extends Dispositivo implements Accionable, Registrable {
    
    public ValvulaRiego(int id, String nombre, String fabricante, double consumoW) {
        super("ValvulaRiego", id, fabricante, consumoW);
    }
    
    @Override
    public void ejecutarAccion() {
        System.out.println("La válvula de riego está abriendo el flujo de agua.");
    }
    
    @Override
    public void registrarEvento(String evento) {
        System.out.println("Evento registrado en Válvula de Riego: " + evento);
    }
    
    
}

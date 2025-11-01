public class Pluviometro extends Dispositivo implements Medible, Accionable {
    public Pluviometro(int id, String nombre, String fabricante, double consumoW) {
        super("Pluviometro", id, fabricante, consumoW);
    }

    @Override
    public Medicion medir() {
        double valor = Math.random() * 200; 
        return new Medicion("Precipitacion", valor, "mm");
    }

    @Override
    public void ejecutarAccion() {
        System.out.println("El pluviómetro está midiendo la precipitación.");
    }
    
    
}

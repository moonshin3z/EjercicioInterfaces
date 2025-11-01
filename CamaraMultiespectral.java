public class CamaraMultiespectral extends Dispositivo implements Medible, Registrable {

    public CamaraMultiespectral(int id, String nombre, String fabricante, double consumoW) {
        super("CamaraMultiespectral", id, fabricante, consumoW);
    }

    @Override
    public Medicion medir() {
        return new Medicion("IndiceVegetacion", Math.random(), "NDVI");
    }

    @Override
    public void registrarEvento(String evento) {
        System.out.println("Evento registrado en CamaraMultiespectral: " + evento);
    }
    
    
}

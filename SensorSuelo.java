public class SensorSuelo extends Dispositivo implements Medible, Registrable {
private String ultimaMedicion;
private String unidad;
private String ubicacion;

public SensorSuelo(int id, String nombre, String fabricante, double consumoW, String ubicacion) {
    super("SensorSuelo", id, fabricante, consumoW);
    this.ubicacion = ubicacion;
    }

public Medicion medir() {
    double valor = Math.random() * 100; 
    this.ultimaMedicion = String.valueOf(valor);
    return new Medicion("Humedad Suelo", valor, "%");
}

public void registrarEvento(String evento) {
    System.out.println("Evento registrado en SensorSuelo: " + evento);
}





}
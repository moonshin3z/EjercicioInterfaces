import java.util.*;

public class Catalogo {
    private List<Dispositivo> dispositivos = new ArrayList<>();

    public void init(){
        dispositivos.add(new SensorSuelo(1,"Sensor Suelo","AgroTech",5,"Parcela A"));
        dispositivos.add(new EstacionMeteorologica(2,"Estación","MeteoLab",15));
        dispositivos.add(new DroneRiego(3,"Drone Riego","AgroFly",80));
        dispositivos.add(new DroneMonitoreo(4,"Drone Monitoreo","SkyView",90));
        dispositivos.add(new ValvulaRiego(5,"Válvula 1","Irriga",2));
        dispositivos.add(new CamaraMultiespectral(6,"Cámara","Spectra",30));
        dispositivos.add(new Pluviometro(7,"Pluviómetro","RainTech",10));
        dispositivos.add(new ActuadorBomba(8,"Bomba","FlowX",25));
        dispositivos.add(new SensorHumedadHoja(10,"Sensor Hoja","GreenSense",6));    
    }

public List<Dispositivo> getDispositivos() {
        return dispositivos;
    }

    public Dispositivo getDispositivoById(int id) {
        for (Dispositivo d : dispositivos) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }   

    public void ordenarPorConsumoAscendente() {
        dispositivos.sort(Comparator.comparingDouble(Dispositivo::getConsumoW));
        for (Dispositivo d : dispositivos) {
            System.out.println(d);
        }
    }

    public Dispositivo buscar(String nombre) {
        for (Dispositivo d : dispositivos) {
            if (d.getNombre().equalsIgnoreCase(nombre)) {
                return d;
            }
        }
        return null;
    }
}
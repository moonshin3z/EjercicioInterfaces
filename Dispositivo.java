public abstract class Dispositivo {
 public String tipo;
 public String nombre;
 public int id;
 public String fabricante;
 public double consumoW;
 
 public Dispositivo(int id,  String nombre,String tipo,  String fabricante, double consumoW) {
     this.tipo = tipo;
     this.id = id;
     this.fabricante = fabricante;
     this.consumoW = consumoW;
     this.nombre = nombre;
 }

 public int getId() {
     return id;
 }
 public String getNombre() {
     return nombre;
 }

 public double getConsumoW() {
     return consumoW;
 }

public String getFabricante() {
     return fabricante;
 }

public String getTipo() {
    return tipo;
}



@Override
public String toString() {
    return "Dispositivo{" +
            "tipo='" + tipo + '\'' +
            ", nombre='" + nombre + '\'' +
            ", id=" + id +
            ", fabricante='" + fabricante + '\'' +
            ", consumoW=" + consumoW +
            '}';

}

@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Dispositivo that = (Dispositivo) obj;
    return id == that.id;
    
}
}
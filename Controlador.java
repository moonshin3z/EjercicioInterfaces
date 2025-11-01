import java.util.*;

public class Controlador {
    private Catalogo catalogo;
    private List<Dispositivo> dispositivos = new ArrayList<>();
    public Scanner sc = new Scanner(System.in);

    public Controlador(Catalogo catalogo) {
        catalogo = new Catalogo();
        catalogo.init();
        dispositivos = catalogo.getDispositivos();
        this.catalogo = catalogo;
        this.dispositivos = dispositivos;
    }
    
    public void ejecutar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione opción: ");
            procesarOpcion(opcion);
        } while (opcion != 5);
    }

    private void mostrarMenu() {
        System.out.println("\n===== MENÚ =====");
        System.out.println("1. Listar dispositivos");
        System.out.println("2. Buscar por ID");
        System.out.println("3. Buscar por nombre");
        System.out.println("4. Ordenar por consumo");
        System.out.println("5. Salir");
    }

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> mostrarLista(catalogo.getDispositivos());
            case 2 -> {
                int id = leerEntero("Ingrese ID: ");
                mostrarDispositivo(catalogo.getDispositivoById(id));
            }
            case 3 -> {
                System.out.print("Ingrese nombre: ");
                String nombre = sc.nextLine();
                mostrarDispositivo(catalogo.buscar(nombre));
            }
            case 4 -> {
                catalogo.ordenarPorConsumoAscendente();
                System.out.println("→ Dispositivos ordenados por consumo eléctrico.");
            }
            case 5 -> System.out.println("Saliendo del programa...");
            default -> System.out.println("Opción no válida. Intente de nuevo.");
        }
    }

    private void mostrarLista(List<Dispositivo> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay dispositivos registrados.");
            return;
        }
        System.out.println("\n--- Lista de dispositivos ---");
        for (Dispositivo d : lista)
            System.out.println("• " + d);
    }

    private void mostrarDispositivo(Dispositivo d) {
        if (d != null)
            System.out.println("→ " + d);
        else
            System.out.println("No se encontró el dispositivo.");
    }

    private int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("Por favor ingrese un número: ");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine(); 
        return valor;
    }

}
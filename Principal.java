public class Principal {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        catalogo.init();

        Controlador app = new Controlador(catalogo);
        app.ejecutar();
    }
}

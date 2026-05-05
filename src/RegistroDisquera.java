public class RegistroDisquera {

    private static RegistroDisquera instancia;

    String[] artistas;
    int cantidadArtistas;

    private RegistroDisquera() {
        artistas = new String[100];
        cantidadArtistas = 0;
    }

    public static RegistroDisquera getInstance() {
        if (instancia == null) {
            instancia = new RegistroDisquera();
        }
        return instancia;
    }

    public void registrarArtista(String nombre) {
        if (cantidadArtistas < artistas.length) {
            artistas[cantidadArtistas] = nombre;
            cantidadArtistas++;
        } else {
            System.out.println("El registro esta lleno.");
        }
    }

    public void mostrarArtistas() {
        System.out.println("Catalogo global artistas");
        for (int i = 0; i < cantidadArtistas; i++) {
            System.out.println((i + 1) + ", " + artistas[i]);
        }
        System.out.println("-------------------------");
    }
}
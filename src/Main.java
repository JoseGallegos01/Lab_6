public class Main {
    public static void main(String[] args) {

        RegistroDisquera departamentoMarketing = RegistroDisquera.getInstance();
        RegistroDisquera departamentoProduccion = RegistroDisquera.getInstance();

        departamentoMarketing.registrarArtista("Dua Lipa");
        departamentoMarketing.registrarArtista("The Weeknd");

        departamentoProduccion.registrarArtista("Rosalía");
        departamentoProduccion.mostrarArtistas();

        boolean esMismaInstancia = (departamentoMarketing == departamentoProduccion);
        System.out.println("\n¿departamentoMarketing y departamentoProduccion apuntan al mismo espacio en memoria?: " + esMismaInstancia);
    }
}
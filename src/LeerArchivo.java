import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeerArchivo {
    public static void main(String[] args) {
        String nombreArchivo = "ejercicio.txt";
        String palabraBuscada = "digo";
        int contador = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                if (linea.contains(palabraBuscada)) {
                    contador++;
                }
            }

            System.out.println("La palabra '" + palabraBuscada + "' aparece en " + contador + " líneas.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
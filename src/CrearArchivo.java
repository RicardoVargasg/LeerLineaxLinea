import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class CrearArchivo {
    public static void main(String[] args) {
        String nombreArchivo = "ejercicio.txt";
        String[] contenido = {
                "Cuando yo digo Diego digo digo.",
                "y cuando digo digo digo diego."
        };

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {
            for (String linea : contenido) {
                bw.write(linea);
                bw.newLine();
            }
            System.out.println("Archivo creado");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
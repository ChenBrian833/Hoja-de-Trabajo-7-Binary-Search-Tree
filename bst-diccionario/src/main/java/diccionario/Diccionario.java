package diccionario;

import java.io.*;
import java.util.*;

/**
 * Clase principal que implementa el Diccionario Francés-Español
 * usando un Árbol Binario de Búsqueda (BST).
 *
 * Procesa un archivo diccionario.txt con pares (francés, español)
 * y traduce un archivo texto.txt de francés a español.
 */
public class Diccionario {

    /** BST que almacena las asociaciones (francés → español) */
    private BinaryTree<Association<String, String>> bst;

    /**
     * Constructor: inicializa el BST vacío.
     */
    public Diccionario() {
        bst = new BinaryTree<>();
    }

    // ─── Carga del diccionario ──────────────────────────────────────────────────

    /**
     * Lee el archivo diccionario.txt y carga las asociaciones en el BST.
     * Cada línea del archivo debe tener el formato: (frances, espanol)
     *
     * @param rutaArchivo ruta al archivo diccionario.txt
     * @throws IOException si no se puede leer el archivo
     */
    public void cargarDiccionario(String rutaArchivo) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(rutaArchivo));
        String linea;

        while ((linea = reader.readLine()) != null) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;

            // Parsear el formato (frances, espanol)
            Association<String, String> asociacion = parsearLinea(linea);
            if (asociacion != null) {
                bst.insert(asociacion);
            }
        }

        reader.close();
    }

    /**
     * Parsea una línea del formato (frances, espanol) y retorna una Association.
     *
     * @param linea línea a parsear
     * @return Association creada, o null si el formato es inválido
     */
    private Association<String, String> parsearLinea(String linea) {
        // Remover paréntesis
        if (!linea.startsWith("(") || !linea.endsWith(")")) {
            return null;
        }

        String contenido = linea.substring(1, linea.length() - 1); // quitar ( y )
        String[] partes = contenido.split(",", 2);

        if (partes.length != 2) {
            return null;
        }

        String frances = partes[0].trim().toLowerCase();
        String espanol = partes[1].trim().toLowerCase();

        return new Association<>(frances, espanol);
    }

    // ─── Recorrido In-Order ─────────────────────────────────────────────────────

    /**
     * Imprime el diccionario completo en orden alfabético (In-order del BST).
     */
    public void imprimirDiccionarioOrdenado() {
        System.out.println("=== Diccionario en orden alfabético (In-order) ===");
        System.out.println(bst.inOrder());
    }

    // ─── Traducción ─────────────────────────────────────────────────────────────

    /**
     * Traduce una palabra del francés al español buscándola en el BST.
     * La búsqueda es case-insensitive.
     *
     * @param palabraFrances la palabra en francés a traducir
     * @return la traducción en español, o null si no está en el diccionario
     */
    public String traducirPalabra(String palabraFrances) {
        // Creamos una Association temporal solo con la clave para buscar
        Association<String, String> clave = new Association<>(palabraFrances.toLowerCase(), null);
        Association<String, String> resultado = bst.search(clave);

        if (resultado != null) {
            return resultado.getValue();
        }
        return null;
    }

    /**
     * Traduce el contenido del archivo texto.txt.
     * Palabras encontradas → traducción en español.
     * Palabras no encontradas → *palabra_original*.
     *
     * @param rutaArchivo ruta al archivo texto.txt
     * @throws IOException si no se puede leer el archivo
     */
    public void traducirTexto(String rutaArchivo) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(rutaArchivo));
        StringBuilder resultado = new StringBuilder();
        String linea;

        System.out.println("\n=== Traducción del texto ===");

        while ((linea = reader.readLine()) != null) {
            // Separar la línea en palabras (preservando separadores)
            String[] tokens = linea.split("(?<=\\s)|(?=\\s)"); // split manteniendo espacios

            for (String token : tokens) {
                String palabra = token.trim();

                if (palabra.isEmpty()) {
                    resultado.append(token);
                    continue;
                }

                // Extraer solo caracteres alfabéticos para buscar
                String soloLetras = palabra.replaceAll("[^a-zA-ZÀ-ÿ]", "");
                String puntuacion = palabra.replaceAll("[a-zA-ZÀ-ÿ]", "");

                if (soloLetras.isEmpty()) {
                    resultado.append(token);
                } else {
                    String traduccion = traducirPalabra(soloLetras);
                    if (traduccion != null) {
                        resultado.append(traduccion).append(puntuacion);
                    } else {
                        resultado.append("*").append(soloLetras).append("*").append(puntuacion);
                    }
                }
            }
            resultado.append("\n");
        }

        reader.close();
        System.out.println(resultado.toString().trim());
    }

    // ─── Profiling ──────────────────────────────────────────────────────────────

    /**
     * Realiza el profiling de las operaciones de inserción y búsqueda
     * midiendo el tiempo de ejecución.
     *
     * @param numPalabras cantidad de palabras a usar en el profiling
     */
    public void realizarProfiling(int numPalabras) {
        System.out.println("\n=== Profiling del BST ===");
        System.out.println("Número de palabras: " + numPalabras);

        BinaryTree<Association<String, String>> arbolPrueba = new BinaryTree<>();

        // Generar palabras aleatorias para el profiling
        List<String> palabras = generarPalabras(numPalabras);

        // --- Profiling de inserción ---
        long inicioInsercion = System.nanoTime();
        for (String palabra : palabras) {
            arbolPrueba.insert(new Association<>(palabra, "traduccion"));
        }
        long finInsercion = System.nanoTime();
        long tiempoInsercion = finInsercion - inicioInsercion;

        System.out.printf("Tiempo total de inserción (%d palabras): %d ns (%.3f ms)%n",
                numPalabras, tiempoInsercion, tiempoInsercion / 1_000_000.0);
        System.out.printf("Tiempo promedio por inserción: %.2f ns%n",
                (double) tiempoInsercion / numPalabras);

        // --- Profiling de búsqueda ---
        long inicioBusqueda = System.nanoTime();
        for (String palabra : palabras) {
            arbolPrueba.search(new Association<>(palabra, null));
        }
        long finBusqueda = System.nanoTime();
        long tiempoBusqueda = finBusqueda - inicioBusqueda;

        System.out.printf("Tiempo total de búsqueda (%d palabras): %d ns (%.3f ms)%n",
                numPalabras, tiempoBusqueda, tiempoBusqueda / 1_000_000.0);
        System.out.printf("Tiempo promedio por búsqueda: %.2f ns%n",
                (double) tiempoBusqueda / numPalabras);

        System.out.println("Tamaño del árbol de prueba: " + arbolPrueba.size());
    }

    /**
     * Genera una lista de palabras pseudo-aleatorias para el profiling.
     *
     * @param cantidad número de palabras a generar
     * @return lista de palabras
     */
    private List<String> generarPalabras(int cantidad) {
        List<String> palabras = new ArrayList<>();
        String letras = "abcdefghijklmnopqrstuvwxyz";
        Random random = new Random(42); // seed fija para reproducibilidad

        for (int i = 0; i < cantidad; i++) {
            int longitud = 3 + random.nextInt(8); // palabras de 3 a 10 letras
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < longitud; j++) {
                sb.append(letras.charAt(random.nextInt(letras.length())));
            }
            palabras.add(sb.toString());
        }

        return palabras;
    }

    // ─── Getters para pruebas ───────────────────────────────────────────────────

    /**
     * Retorna el BST del diccionario (para pruebas unitarias).
     *
     * @return el árbol BST
     */
    public BinaryTree<Association<String, String>> getBST() {
        return bst;
    }

    // ─── Main ───────────────────────────────────────────────────────────────────

    /**
     * Método principal que ejecuta el programa completo.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Diccionario diccionario = new Diccionario();

        String rutaDiccionario = "resources/diccionario.txt";
        String rutaTexto = "resources/texto.txt";

        // 1. Cargar el diccionario desde archivo
        System.out.println("Cargando diccionario desde: " + rutaDiccionario);
        try {
            diccionario.cargarDiccionario(rutaDiccionario);
            System.out.println("Diccionario cargado. Total de palabras: " + diccionario.getBST().size());
        } catch (IOException e) {
            System.err.println("Error al leer el diccionario: " + e.getMessage());
            return;
        }

        // 2. Imprimir diccionario en orden In-order
        diccionario.imprimirDiccionarioOrdenado();

        // 3. Traducir el archivo de texto
        System.out.println("\nTraduciendo texto desde: " + rutaTexto);
        try {
            diccionario.traducirTexto(rutaTexto);
        } catch (IOException e) {
            System.err.println("Error al leer el texto: " + e.getMessage());
        }

        // 4. Profiling con diferentes cantidades de palabras
        diccionario.realizarProfiling(1000);
        diccionario.realizarProfiling(10000);
        diccionario.realizarProfiling(50000);
    }
}

package diccionario;

/**
 * Pruebas unitarias para BinaryTree y Diccionario.
 * 
 * Cubre:
 *   - insert(): casos normales, duplicados, múltiples inserciones
 *   - search(): elemento presente, ausente, árbol vacío, case-insensitive
 *
 * Se usa un framework casero (sin JUnit) para mantener la simplicidad.
 */
public class BSTTest {

    // ─── Contadores ─────────────────────────────────────────────────────────────

    private static int totalPruebas = 0;
    private static int pruebsAprobadas = 0;
    private static int pruebasFallidas = 0;

    // ─── Helpers ────────────────────────────────────────────────────────────────

    private static void assertEquals(Object esperado, Object actual, String nombrePrueba) {
        totalPruebas++;
        boolean iguales = (esperado == null && actual == null)
                || (esperado != null && esperado.equals(actual));
        if (iguales) {
            pruebsAprobadas++;
            System.out.println("  [PASS] " + nombrePrueba);
        } else {
            pruebasFallidas++;
            System.out.println("  [FAIL] " + nombrePrueba);
            System.out.println("         Esperado: " + esperado);
            System.out.println("         Actual:   " + actual);
        }
    }

    private static void assertNull(Object actual, String nombrePrueba) {
        assertEquals(null, actual, nombrePrueba);
    }

    private static void assertNotNull(Object actual, String nombrePrueba) {
        totalPruebas++;
        if (actual != null) {
            pruebsAprobadas++;
            System.out.println("  [PASS] " + nombrePrueba);
        } else {
            pruebasFallidas++;
            System.out.println("  [FAIL] " + nombrePrueba + " (valor nulo inesperado)");
        }
    }

    // ─── Tests de insert ────────────────────────────────────────────────────────

    private static void testInsertArbolVacio() {
        System.out.println("\n[insert] Árbol vacío:");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();

        assertEquals(0, bst.size(), "Tamaño inicial es 0");

        bst.insert(new Association<>("maison", "casa"));
        assertEquals(1, bst.size(), "Tamaño es 1 después de insertar un elemento");
    }

    private static void testInsertVariosElementos() {
        System.out.println("\n[insert] Múltiples elementos:");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();

        bst.insert(new Association<>("oui", "si"));
        bst.insert(new Association<>("maison", "casa"));
        bst.insert(new Association<>("devoirs", "tarea"));
        bst.insert(new Association<>("femme", "mujer"));
        bst.insert(new Association<>("chien", "perro"));
        bst.insert(new Association<>("ville", "pueblo"));

        assertEquals(6, bst.size(), "Tamaño es 6 después de insertar 6 elementos");
    }

    private static void testInsertDuplicado() {
        System.out.println("\n[insert] Duplicados no se insertan:");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();

        bst.insert(new Association<>("maison", "casa"));
        bst.insert(new Association<>("maison", "casa")); // duplicado
        bst.insert(new Association<>("maison", "hogar")); // misma clave, otro valor

        assertEquals(1, bst.size(), "Tamaño sigue siendo 1 con duplicados");
    }

    private static void testInsertOrdenInOrder() {
        System.out.println("\n[insert] In-order produce orden alfabético:");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();

        // Insertar en el mismo orden que el ejemplo del PDF
        bst.insert(new Association<>("oui", "si"));
        bst.insert(new Association<>("maison", "casa"));
        bst.insert(new Association<>("devoirs", "tarea"));
        bst.insert(new Association<>("femme", "mujer"));
        bst.insert(new Association<>("chien", "perro"));
        bst.insert(new Association<>("ville", "pueblo"));

        String inorder = bst.inOrder();
        String esperado = "(chien, perro) (devoirs, tarea) (femme, mujer) (maison, casa) (oui, si) (ville, pueblo)";
        assertEquals(esperado, inorder, "In-order produce secuencia correcta (ejemplo del PDF)");
    }

    // ─── Tests de search ────────────────────────────────────────────────────────

    private static void testSearchEnArbolVacio() {
        System.out.println("\n[search] Árbol vacío:");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();

        Association<String, String> resultado = bst.search(new Association<>("maison", null));
        assertNull(resultado, "Búsqueda en árbol vacío retorna null");
    }

    private static void testSearchElementoPresente() {
        System.out.println("\n[search] Elemento presente:");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();

        bst.insert(new Association<>("maison", "casa"));
        bst.insert(new Association<>("chien", "perro"));
        bst.insert(new Association<>("oui", "si"));

        Association<String, String> resultado = bst.search(new Association<>("chien", null));
        assertNotNull(resultado, "Búsqueda de 'chien' no retorna null");
        assertEquals("perro", resultado.getValue(), "Traducción de 'chien' es 'perro'");
    }

    private static void testSearchElementoAusente() {
        System.out.println("\n[search] Elemento no presente:");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();

        bst.insert(new Association<>("maison", "casa"));
        bst.insert(new Association<>("chien", "perro"));

        Association<String, String> resultado = bst.search(new Association<>("chat", null));
        assertNull(resultado, "Búsqueda de 'chat' (no existe) retorna null");
    }

    private static void testSearchTodasLasPalabrasDelEjemplo() {
        System.out.println("\n[search] Todas las palabras del ejemplo del PDF:");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();

        String[][] datos = {
                {"oui", "si"}, {"maison", "casa"}, {"devoirs", "tarea"},
                {"femme", "mujer"}, {"chien", "perro"}, {"ville", "pueblo"}
        };

        for (String[] par : datos) {
            bst.insert(new Association<>(par[0], par[1]));
        }

        for (String[] par : datos) {
            Association<String, String> resultado = bst.search(new Association<>(par[0], null));
            assertNotNull(resultado, "Encontró '" + par[0] + "'");
            assertEquals(par[1], resultado.getValue(), "Traducción de '" + par[0] + "' es '" + par[1] + "'");
        }
    }

    private static void testSearchRaiz() {
        System.out.println("\n[search] Búsqueda de la raíz:");
        BinaryTree<Association<String, String>> bst = new BinaryTree<>();
        bst.insert(new Association<>("oui", "si"));
        bst.insert(new Association<>("maison", "casa"));

        // "oui" fue insertado primero, es la raíz
        Association<String, String> resultado = bst.search(new Association<>("oui", null));
        assertNotNull(resultado, "Encontró la raíz 'oui'");
        assertEquals("si", resultado.getValue(), "Traducción de 'oui' es 'si'");
    }

    // ─── Tests del Diccionario ──────────────────────────────────────────────────

    private static void testDiccionarioTraduccionDirecta() {
        System.out.println("\n[Diccionario] Traducción directa:");
        Diccionario dic = new Diccionario();
        BinaryTree<Association<String, String>> bst = dic.getBST();

        bst.insert(new Association<>("femme", "mujer"));
        bst.insert(new Association<>("ville", "pueblo"));
        bst.insert(new Association<>("devoirs", "tarea"));

        assertEquals("mujer", dic.traducirPalabra("femme"), "Traducción de 'femme' → 'mujer'");
        assertEquals("pueblo", dic.traducirPalabra("ville"), "Traducción de 'ville' → 'pueblo'");
        assertEquals("tarea", dic.traducirPalabra("devoirs"), "Traducción de 'devoirs' → 'tarea'");
    }

    private static void testDiccionarioPalabraNoExiste() {
        System.out.println("\n[Diccionario] Palabra no encontrada:");
        Diccionario dic = new Diccionario();
        dic.getBST().insert(new Association<>("maison", "casa"));

        String resultado = dic.traducirPalabra("chat");
        assertNull(resultado, "Traducción de 'chat' (no existe) retorna null");
    }

    private static void testDiccionarioCaseInsensitive() {
        System.out.println("\n[Diccionario] Case-insensitive:");
        Diccionario dic = new Diccionario();
        dic.getBST().insert(new Association<>("femme", "mujer"));

        assertEquals("mujer", dic.traducirPalabra("Femme"), "Búsqueda 'Femme' (mayúscula inicial)");
        assertEquals("mujer", dic.traducirPalabra("FEMME"), "Búsqueda 'FEMME' (todo mayúscula)");
        assertEquals("mujer", dic.traducirPalabra("femme"), "Búsqueda 'femme' (minúscula)");
    }

    // ─── Main ───────────────────────────────────────────────────────────────────

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("   PRUEBAS UNITARIAS - BST Diccionario");
        System.out.println("============================================");

        // --- Tests de insert ---
        System.out.println("\n>>> Tests de insert()");
        testInsertArbolVacio();
        testInsertVariosElementos();
        testInsertDuplicado();
        testInsertOrdenInOrder();

        // --- Tests de search ---
        System.out.println("\n>>> Tests de search()");
        testSearchEnArbolVacio();
        testSearchElementoPresente();
        testSearchElementoAusente();
        testSearchTodasLasPalabrasDelEjemplo();
        testSearchRaiz();

        // --- Tests del Diccionario ---
        System.out.println("\n>>> Tests de Diccionario");
        testDiccionarioTraduccionDirecta();
        testDiccionarioPalabraNoExiste();
        testDiccionarioCaseInsensitive();

        // --- Resumen ---
        System.out.println("\n============================================");
        System.out.printf("  TOTAL: %d pruebas | %d PASS | %d FAIL%n",
                totalPruebas, pruebsAprobadas, pruebasFallidas);
        System.out.println("============================================");

        if (pruebasFallidas > 0) {
            System.exit(1);
        }
    }
}

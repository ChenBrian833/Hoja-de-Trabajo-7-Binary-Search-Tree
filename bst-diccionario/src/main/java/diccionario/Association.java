package diccionario;

/**
 * Clase que representa una asociación clave-valor.
 * Utilizada para almacenar pares (francés, español) en el diccionario.
 *
 * Referencia: Bailey, D. (2007). Java Structures: Data Structures in Java
 *             for the Principled Programmer. Chapter 12.
 *
 * @param <K> Tipo de la clave (key) - palabra en francés
 * @param <V> Tipo del valor (value) - traducción en español
 */
public class Association<K extends Comparable<K>, V> implements Comparable<Association<K, V>> {

    private K key;
    private V value;

    /**
     * Constructor que inicializa la asociación con clave y valor.
     *
     * @param key   Clave de la asociación (palabra en francés)
     * @param value Valor de la asociación (traducción en español)
     */
    public Association(K key, V value) {
        this.key = key;
        this.value = value;
    }

    /**
     * Retorna la clave de la asociación.
     *
     * @return la clave
     */
    public K getKey() {
        return key;
    }

    /**
     * Retorna el valor de la asociación.
     *
     * @return el valor
     */
    public V getValue() {
        return value;
    }

    /**
     * Modifica el valor de la asociación.
     *
     * @param value nuevo valor
     */
    public void setValue(V value) {
        this.value = value;
    }

    /**
     * Compara esta asociación con otra basándose en la clave.
     *
     * @param other la otra asociación a comparar
     * @return negativo si this < other, 0 si son iguales, positivo si this > other
     */
    @Override
    public int compareTo(Association<K, V> other) {
        return this.key.compareTo(other.key);
    }

    /**
     * Representación en cadena de la asociación en formato (francés, español).
     *
     * @return String con el formato (key, value)
     */
    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
}

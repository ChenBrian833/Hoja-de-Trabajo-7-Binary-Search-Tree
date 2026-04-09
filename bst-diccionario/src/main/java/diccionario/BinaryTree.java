package diccionario;

/**
 * Implementación de un Árbol Binario de Búsqueda (BST) genérico.
 *
 * Referencia: Bailey, D. (2007). Java Structures: Data Structures in Java
 *             for the Principled Programmer. McGraw-Hill. Chapter 12.
 *             Se usó como guía conceptual; la implementación fue desarrollada
 *             de forma independiente para este ejercicio.
 *
 * @param <E> Tipo de elemento almacenado, debe ser Comparable
 */
public class BinaryTree<E extends Comparable<E>> {

    // ─── Nodo interno ───────────────────────────────────────────────────────────

    /**
     * Nodo del árbol binario.
     */
    private static class Node<E> {
        E data;
        Node<E> left;
        Node<E> right;

        Node(E data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // ─── Atributos ──────────────────────────────────────────────────────────────

    private Node<E> root;
    private int size;

    // ─── Constructor ────────────────────────────────────────────────────────────

    /**
     * Crea un árbol binario de búsqueda vacío.
     */
    public BinaryTree() {
        root = null;
        size = 0;
    }

    // ─── Inserción ──────────────────────────────────────────────────────────────

    /**
     * Inserta un elemento en el árbol BST.
     * Si el elemento ya existe (misma clave), no lo duplica.
     *
     * @param element el elemento a insertar
     */
    public void insert(E element) {
        root = insertRecursive(root, element);
    }

    /**
     * Método auxiliar recursivo para insertar.
     *
     * @param node    nodo actual de la recursión
     * @param element elemento a insertar
     * @return el nodo actualizado
     */
    private Node<E> insertRecursive(Node<E> node, E element) {
        // Caso base: posición encontrada
        if (node == null) {
            size++;
            return new Node<>(element);
        }

        int cmp = element.compareTo(node.data);

        if (cmp < 0) {
            // El elemento va en el subárbol izquierdo
            node.left = insertRecursive(node.left, element);
        } else if (cmp > 0) {
            // El elemento va en el subárbol derecho
            node.right = insertRecursive(node.right, element);
        }
        // Si cmp == 0, el elemento ya existe; no se inserta duplicado

        return node;
    }

    // ─── Búsqueda ───────────────────────────────────────────────────────────────

    /**
     * Busca un elemento en el árbol BST.
     *
     * @param element el elemento a buscar (se usa compareTo para la comparación)
     * @return el elemento encontrado, o null si no existe
     */
    public E search(E element) {
        return searchRecursive(root, element);
    }

    /**
     * Método auxiliar recursivo para buscar.
     *
     * @param node    nodo actual de la recursión
     * @param element elemento a buscar
     * @return el elemento encontrado o null
     */
    private E searchRecursive(Node<E> node, E element) {
        // Caso base: no encontrado
        if (node == null) {
            return null;
        }

        int cmp = element.compareTo(node.data);

        if (cmp == 0) {
            return node.data; // Encontrado
        } else if (cmp < 0) {
            return searchRecursive(node.left, element); // Buscar en subárbol izquierdo
        } else {
            return searchRecursive(node.right, element); // Buscar en subárbol derecho
        }
    }

    // ─── Recorrido In-Order ─────────────────────────────────────────────────────

    /**
     * Recorre el árbol en orden (In-order: izquierda, raíz, derecha).
     * Produce los elementos ordenados de menor a mayor.
     *
     * @return String con todos los elementos en orden
     */
    public String inOrder() {
        StringBuilder sb = new StringBuilder();
        inOrderRecursive(root, sb);
        return sb.toString().trim();
    }

    /**
     * Método auxiliar recursivo para recorrido in-order.
     *
     * @param node nodo actual
     * @param sb   StringBuilder donde se acumulan los resultados
     */
    private void inOrderRecursive(Node<E> node, StringBuilder sb) {
        if (node == null) return;

        inOrderRecursive(node.left, sb);
        sb.append(node.data.toString()).append(" ");
        inOrderRecursive(node.right, sb);
    }

    // ─── Utilidades ─────────────────────────────────────────────────────────────

    /**
     * Retorna el número de elementos en el árbol.
     *
     * @return tamaño del árbol
     */
    public int size() {
        return size;
    }

    /**
     * Verifica si el árbol está vacío.
     *
     * @return true si está vacío, false si tiene elementos
     */
    public boolean isEmpty() {
        return root == null;
    }
}

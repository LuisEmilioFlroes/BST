package umg.edu.progra.arboles;

/**
 * Clase principal que demuestra el uso del Arbol Binario de Busqueda (BST)
 * implementado manualmente, sin usar librerias como java.util.
 *
 * Ejecucion sugerida:
 *   1. mvn compile
 *   2. mvn exec:java -Dexec.mainClass="umg.edu.progra.arboles.Principal"
 *
 * @author Walter Cordova
 */
public class Principal {

    public static void main(String[] args) {

        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();

        /*
         * Insertamos estos valores para formar el siguiente BST:
         *
         *               50
         *              /  \
         *            30    70
         *           /  \   / \
         *          20  40 60  80
         *         /
         *        10
         */
        int[] valores = { 50, 30, 70, 20, 40, 60, 80, 10 };
        for (int v : valores) {
            arbol.insertar(v);
        }

        System.out.println("===== Arbol Binario de Busqueda =====");
        System.out.println("Tamanio: " + arbol.tamanio());
        System.out.println("Altura:  " + arbol.altura());
        System.out.println("Minimo:  " + arbol.minimo());
        System.out.println("Maximo:  " + arbol.maximo());
        System.out.println("Hojas:   " + arbol.contarHojas());

        System.out.println("\n--- Representacion visual (rotada 90 grados) ---");
        arbol.imprimirArbol();

        System.out.println("\n--- Recorridos ---");
        System.out.print("InOrden    (ascendente): ");
        arbol.inOrden();

        System.out.print("PreOrden   (raiz primero): ");
        arbol.preOrden();

        System.out.print("PostOrden  (raiz al final): ");
        arbol.postOrden();

        System.out.print("Por niveles (BFS):         ");
        arbol.recorridoPorNiveles();

        System.out.println("\n--- Busquedas ---");
        System.out.println("Contiene 40? " + arbol.contiene(40));
        System.out.println("Contiene 99? " + arbol.contiene(99));

        System.out.println("\n--- Eliminacion ---");
        System.out.println("Eliminando 20 (nodo con 1 hijo)...");
        arbol.eliminar(20);
        System.out.print("InOrden tras eliminar 20: ");
        arbol.inOrden();

        System.out.println("Eliminando 30 (nodo con 2 hijos)...");
        arbol.eliminar(30);
        System.out.print("InOrden tras eliminar 30: ");
        arbol.inOrden();

        System.out.println("Eliminando 50 (raiz)...");
        arbol.eliminar(50);
        System.out.print("InOrden tras eliminar la raiz: ");
        arbol.inOrden();

        System.out.println("\n--- Estado final ---");
        arbol.imprimirArbol();
        System.out.println("Tamanio final: " + arbol.tamanio());
        System.out.println("Altura final:  " + arbol.altura());

        // ============================================================
        // PROBLEMA 1 — contarNodos recursivo
        // ============================================================
        ArbolBinarioBusqueda arbol2 = new ArbolBinarioBusqueda();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80, 10}) {
            arbol2.insertar(v);
        }
        System.out.println("\n===== Problema 1: contarNodos() =====");
        System.out.println("tamanio()    (campo): " + arbol2.tamanio());
        System.out.println("contarNodos (recursivo): " + arbol2.contarNodos());
        arbol2.insertar(5);
        System.out.println("Tras insertar 5 -> tamanio(): " + arbol2.tamanio()
                + "  contarNodos(): " + arbol2.contarNodos());
        arbol2.eliminar(5);
        System.out.println("Tras eliminar 5 -> tamanio(): " + arbol2.tamanio()
                + "  contarNodos(): " + arbol2.contarNodos());

        // ============================================================
        // PROBLEMA 2 — esBalanceado
        // ============================================================
        System.out.println("\n===== Problema 2: esBalanceado() =====");
        System.out.println("Arbol balanceado (50,30,70,...): " + arbol2.esBalanceado());

        ArbolBinarioBusqueda desbalanceado = new ArbolBinarioBusqueda();
        for (int v : new int[]{1, 2, 3, 4, 5}) {
            desbalanceado.insertar(v);
        }
        System.out.println("Arbol desbalanceado (1,2,3,4,5 en orden): " + desbalanceado.esBalanceado());

        // ============================================================
        // PROBLEMA 3 — esBSTValido
        // ============================================================
        System.out.println("\n===== Problema 3: esBSTValido() =====");
        System.out.println("Arbol valido (insertado correctamente): " + arbol2.esBSTValido());

        // Arbol "roto": se manipulan nodos directamente
        ArbolBinarioBusqueda roto = new ArbolBinarioBusqueda();
        roto.insertar(50);
        roto.insertar(30);
        roto.insertar(70);
        // Corrompemos manualmente: ponemos 80 en el subarbol izquierdo
        roto.getRaiz().izquierdo.dato = 80;
        System.out.println("Arbol roto (nodo izquierdo = 80 > raiz 50): " + roto.esBSTValido());

        // ============================================================
        // PROBLEMA 4 — ancestroComunMasBajo (LCA)
        // ============================================================
        System.out.println("\n===== Problema 4: ancestroComunMasBajo() =====");
        System.out.println("lca(10, 40) -> esperado 30: " + arbol2.ancestroComunMasBajo(10, 40));
        System.out.println("lca(10, 80) -> esperado 50: " + arbol2.ancestroComunMasBajo(10, 80));
        System.out.println("lca(60, 80) -> esperado 70: " + arbol2.ancestroComunMasBajo(60, 80));
        try {
            arbol2.ancestroComunMasBajo(10, 99);
        } catch (IllegalArgumentException e) {
            System.out.println("lca(10, 99) -> excepcion: " + e.getMessage());
        }

        // ============================================================
        // PROBLEMA 5 — invertir (espejo)
        // ============================================================
        System.out.println("\n===== Problema 5: invertir() =====");
        ArbolBinarioBusqueda arbol3 = new ArbolBinarioBusqueda();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80, 10}) {
            arbol3.insertar(v);
        }
        System.out.println("--- Antes de invertir ---");
        arbol3.imprimirArbol();
        System.out.print("InOrden antes: ");
        arbol3.inOrden();

        arbol3.invertir();

        System.out.println("--- Despues de invertir ---");
        arbol3.imprimirArbol();
        System.out.print("InOrden despues (descendente): ");
        arbol3.inOrden();
    }
}

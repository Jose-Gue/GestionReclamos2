package gestionreclamos;

import java.util.ArrayList;

public class OrdenadorReclamos {

    // 1. MÉTODO CUADRÁTICO: Bubble Sort (Complejidad O(n^2))
    // Ordena los reclamos basándose en su Nivel de Prioridad
    public void ordenarBurbujaPorPrioridad(ArrayList<Reclamo> lista) {
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Asume que la prioridad es numérica en tu clase Reclamo (ej. 1=Alta, 3=Baja)
                if (lista.get(j).getPrioridad() > lista.get(j + 1).getPrioridad()) {
                    Reclamo temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }
        System.out.println("Lista ordenada por prioridad (Bubble Sort).");
    }

    // 2. MÉTODO EFICIENTE Y DIVIDE AND CONQUER: Quick Sort (Complejidad O(n \log n))
    // Ordena los reclamos basándose en su Código
    public void quickSortPorCodigo(ArrayList<Reclamo> lista, int inicio, int fin) {
        if (inicio < fin) {
            int indiceParticion = particion(lista, inicio, fin);
            // Llamadas recursivas (Divide and Conquer)
            quickSortPorCodigo(lista, inicio, indiceParticion - 1);
            quickSortPorCodigo(lista, indiceParticion + 1, fin);
        }
    }

    private int particion(ArrayList<Reclamo> lista, int inicio, int fin) {
        int pivote = lista.get(fin).getCodigo();
        int i = (inicio - 1);

        for (int j = inicio; j < fin; j++) {
            if (lista.get(j).getCodigo() <= pivote) {
                i++;
                // Intercambio
                Reclamo temp = lista.get(i);
                lista.set(i, lista.get(j));
                lista.set(j, temp);
            }
        }
        // Colocar el pivote en su posición correcta
        Reclamo temp = lista.get(i + 1);
        lista.set(i + 1, lista.get(fin));
        lista.set(fin, temp);
        
        return i + 1;
    }

    // 3. BÚSQUEDA BINARIA (Complejidad O(\log n))
    // OJO: La lista DEBE estar ordenada por código (puedes usar QuickSort antes) para que esto funcione
    public Reclamo busquedaBinariaPorCodigo(ArrayList<Reclamo> listaOrdenada, int codigoBuscado) {
        int inicio = 0;
        int fin = listaOrdenada.size() - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            int codigoMedio = listaOrdenada.get(medio).getCodigo();

            if (codigoMedio == codigoBuscado) {
                return listaOrdenada.get(medio); // Encontrado
            }
            if (codigoMedio < codigoBuscado) {
                inicio = medio + 1; // Buscar en la mitad derecha
            } else {
                fin = medio - 1; // Buscar en la mitad izquierda
            }
        }
        return null; // No encontrado
    }
}
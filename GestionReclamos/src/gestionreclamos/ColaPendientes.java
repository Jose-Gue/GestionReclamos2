
package gestionreclamos;


import java.util.ArrayList;

public class ColaPendientes {
    
    private ArrayList<Reclamo> cola;
    
    public ColaPendientes() {
        this.cola = new ArrayList<>();
    }
    
    public void encolar(Reclamo reclamo) {
        cola.add(reclamo);
    }
    
    public Reclamo desencolar() {
        if (estaVacia()) {
            System.out.println("No hay reclamos pendientes.");
            return null;
        }
        // Remueve y retorna el primer elemento indice 0
        return cola.remove(0);
    }
    
    public Reclamo verFrente() {
        if (estaVacia()) {
            return null;
        }
        return cola.get(0);
    }
    
    public boolean estaVacia() {
        return cola.isEmpty();
    }
    
    public int tamanio() {
        return cola.size();
    }
}

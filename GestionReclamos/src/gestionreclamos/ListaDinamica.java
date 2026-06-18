
package gestionreclamos;

public class ListaDinamica {
    private NodoReclamo cabeza;
    
    public ListaDinamica(){
        this.cabeza = null;
        
    }
    
    public void agregar(Reclamo reclamo){
        NodoReclamo nuevoNodo = new NodoReclamo(reclamo);
        
        if(cabeza == null){
            cabeza = nuevoNodo;
        }else{
            NodoReclamo nodoActual  = cabeza;
            while(nodoActual.getSiguiente() != null){
                nodoActual = nodoActual.getSiguiente();
                
            }
            nodoActual.setSiguiente(nuevoNodo);
            
        }
        
    }
}

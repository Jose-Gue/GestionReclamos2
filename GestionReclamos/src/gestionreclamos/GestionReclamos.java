
package gestionreclamos;

import java.util.Scanner;
import java.util.ArrayList;

public class GestionReclamos {

   
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        ListaDinamica listaReclamos = new ListaDinamica();
        ArbolReclamos arbolReclamos = new ArbolReclamos();
        ColaPendientes pendientes = new ColaPendientes();
        PilaHistorial historial = new PilaHistorial();
        OrdenadorReclamos ordenador = new OrdenadorReclamos();
        ArrayList<Reclamo> listaParaOrdenar = new ArrayList<>();
        
        
        int opcion;

        do {
            System.out.println("\n--- SISTEMA DE GESTION DE RECLAMOS ---");
            System.out.println("1. Agregar reclamo");
            System.out.println("2. Atender próximo reclamo (Cola)");
            System.out.println("3. Buscar reclamo por código (Árbol BST)");
            System.out.println("4. Ver historial de acciones (Pila)");
            System.out.println("5. Mostrar reclamos ordenados");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
                    
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer del enter

            switch (opcion) {
                case 1:   
                    System.out.print("Ingrese Código: ");
                    int codigo = sc.nextInt(); sc.nextLine();
                    System.out.print("Ingrese Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese RUT: ");
                    String rut = sc.nextLine();
                    System.out.print("Ingrese Tipo: ");
                    String tipo = sc.nextLine();
                    System.out.print("Ingrese Descripción: ");
                    String desc = sc.nextLine();
                    System.out.print("Ingrese Fecha Ingreso: ");
                    String fecha = sc.nextLine();
                    System.out.print("Ingrese Prioridad (1-3): ");
                    int prioridad = sc.nextInt(); sc.nextLine();
                    System.out.print("Ingrese Fecha Límite: ");
                    String fechaLimite = sc.nextLine();
    
    
                    Reclamo nuevoReclamo = new Reclamo(codigo, nombre, rut, tipo, desc, fecha, "Pendiente", prioridad, fechaLimite);
                    
                    listaReclamos.agregar(nuevoReclamo);
                    arbolReclamos.insertar(nuevoReclamo);
                    pendientes.encolar(nuevoReclamo);
                    listaParaOrdenar.add(nuevoReclamo);
                    
                    historial.apilar("Reclamo ingresado (Código: " + codigo + ")");
                    System.out.println("-> RECLAMO CREADO CON ÉXITO");
                    break;

                case 2:
                    Reclamo atendido = pendientes.desencolar();
                    if(atendido != null){
                        System.out.println("-> Atendiendo reclamo de '" + atendido.getNombre() + "' (Código: " + atendido.getCodigo() + ")");
                        historial.apilar("Reclamo atendido (Código: " + atendido.getCodigo() + ")");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el código a buscar: ");
                    int codBusqueda = sc.nextInt();
                    
                    Reclamo encontrado = arbolReclamos.buscar(codBusqueda);
                    if(encontrado != null){
                        System.out.println("-> Reclamo encontrado: " + encontrado.getNombre() + " | Prioridad: " + encontrado.getPrioridad());
                    } else {
                        System.out.println("-> No se encontró ningún reclamo.");
                    }
                    break;

                case 4:
                    System.out.println("\n-> HISTORIAL DE ACCIONES");
                    historial.mostrarHistorial();
                    break;

                case 5:
                    System.out.println("1. Por Prioridad (Burbuja) | 2. Por Código (Quick Sort)");
                    System.out.print("Opción: ");
                    int opcOrden = sc.nextInt();
                    
                    if(opcOrden == 1){
                        ordenador.ordenarBurbujaPorPrioridad(listaParaOrdenar);
                    } else if(opcOrden == 2){
                        ordenador.quickSortPorCodigo(listaParaOrdenar, 0, listaParaOrdenar.size() - 1);
                        System.out.println("Lista ordenada por código (Quick Sort).");
                    }
                    
                    for (Reclamo r : listaParaOrdenar) {
                        System.out.println("Código: " + r.getCodigo() + " | Prioridad: " + r.getPrioridad() + " | Nombre: " + r.getNombre());
                    }
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 6);
        
        sc.close();
    }
}
    


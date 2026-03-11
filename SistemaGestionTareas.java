import java.util.ArrayList;
import java.util.List;
/*
 * PARTE 1 - Análisis de Complejidad Temporal (Big O)
 *
 * Fragmento 1: encontrarMaximo → O(n)
 *   Tiene un for que recorre todo el array de principio a fin.
 *   Si el array tiene n elementos, el ciclo se ejecuta n veces,
 *   así que la complejidad crece de forma lineal.
 *
 * Fragmento 2: esPrimo → O(√n)
 *   El for no llega hasta n sino hasta la raíz cuadrada de n.
 *   Por ejemplo, si n = 100 el ciclo solo hace ~10 iteraciones.
 *   Eso lo hace más eficiente que O(n).
 *
 * Fragmento 3: imprimirMatriz → O(n*m)
 *   Hay un for dentro de otro for. El primero recorre las filas
 *   y el segundo las columnas, entonces en total se visitan n*m
 *   elementos. Si la matriz fuera cuadrada sería O(n²).
 *
 * Fragmento 4: busquedaBinaria → O(log n)
 *   En cada vuelta del while el espacio de búsqueda se divide
 *   a la mitad. Si empieza con 1000 elementos, al siguiente paso
 *   son 500, luego 250, etc. Por eso no crece linearmente sino
 *   de forma logarítmica.
 */

class Tarea {
    private int id;
    private String descripcion;
    private int prioridad;
    private boolean completada;
    public Tarea(int id, String descripcion, int prioridad) {
        this.id = id;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = false;
    }
    public int getId() { return id; }
    public String getDescripcion() { return descripcion; }
    public int getPrioridad() { return prioridad; }
    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }
    @Override
    public String toString() {
        String estado = completada ? "[OK]" : "[--]";
        return String.format("[%s] ID:%d | Prioridad:%d | %s", estado, id, prioridad, descripcion);
    }
}
public class SistemaGestionTareas {
    private ArrayList<Tarea> tareas;
    public SistemaGestionTareas() {
        tareas = new ArrayList<>();
    }
    // O(1) - ArrayList.add() inserta al final en tiempo constante amortizado
    public void agregarTarea(Tarea tarea) {
        tareas.add(tarea);
        System.out.println("Tarea agregada: " + tarea.getDescripcion());
    }
    // O(n) - recorre toda la lista para imprimir cada elemento
    public void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
            return;
        }
        System.out.println("\n--- Lista de tareas ---");
        for (Tarea t : tareas) {
            System.out.println(t);
        }
    }
    // O(n) - en el peor caso el id buscado está al final o no existe
    public Tarea buscarPorId(int id) {
        for (Tarea t : tareas) {
            if (t.getId() == id) return t;
        }
        return null;
    }
    // O(n) - usa buscarPorId que ya es O(n)
    public boolean marcarCompletada(int id) {
        Tarea t = buscarPorId(id);
        if (t != null) {
            t.setCompletada(true);
            System.out.println("Tarea " + id + " marcada como completada.");
            return true;
        }
        System.out.println("No se encontro la tarea con ID " + id);
        return false;
    }
    // O(n) - busca y luego elimina; ArrayList.remove(Object) es O(n) internamente
    public boolean eliminarTarea(int id) {
        Tarea t = buscarPorId(id);
        if (t != null) {
            tareas.remove(t);
            System.out.println("Tarea " + id + " eliminada.");
            return true;
        }
        System.out.println("No se encontro la tarea con ID " + id);
        return false;
    }
    // O(n) - recorre todas las tareas filtrando las que aun no estan completadas
    public List<Tarea> obtenerTareasPendientes() {
        List<Tarea> pendientes = new ArrayList<>();
        for (Tarea t : tareas) {
            if (!t.isCompletada()) pendientes.add(t);
        }
        return pendientes;
    }
    // O(n) - igual que el anterior pero filtra por el valor de prioridad
    public List<Tarea> obtenerTareasPorPrioridad(int prioridad) {
        List<Tarea> resultado = new ArrayList<>();
        for (Tarea t : tareas) {
            if (t.getPrioridad() == prioridad) resultado.add(t);
        }
        return resultado;
    }
    public static void main(String[] args) {
        SistemaGestionTareas sistema = new SistemaGestionTareas();
        System.out.println("=== CASOS DE PRUEBA ===\n");
        System.out.println(">> Agregando tareas:");
        sistema.agregarTarea(new Tarea(1, "Estudiar para el parcial de estructuras", 5));
        sistema.agregarTarea(new Tarea(2, "Entregar taller de complejidad", 5));
        sistema.agregarTarea(new Tarea(3, "Leer capitulo 4 del libro", 3));
        sistema.agregarTarea(new Tarea(4, "Revisar apuntes de clase", 2));
        sistema.agregarTarea(new Tarea(5, "Hacer ejercicios de LeetCode", 4));
        sistema.agregarTarea(new Tarea(6, "Organizar el escritorio", 1));
        sistema.listarTareas();
        System.out.println("\n>> Buscar tarea con ID 3:");
        Tarea encontrada = sistema.buscarPorId(3);
        if (encontrada != null) System.out.println(encontrada);
        System.out.println("\n>> Buscar tarea con ID 99 (no existe):");
        Tarea noExiste = sistema.buscarPorId(99);
        System.out.println(noExiste == null ? "Tarea no encontrada." : noExiste);
        System.out.println("\n>> Marcar tareas 1 y 2 como completadas:");
        sistema.marcarCompletada(1);
        sistema.marcarCompletada(2);
        sistema.marcarCompletada(99);
        System.out.println("\n>> Tareas pendientes:");
        List<Tarea> pendientes = sistema.obtenerTareasPendientes();
        for (Tarea t : pendientes) System.out.println(t);
        System.out.println("\n>> Tareas con prioridad 5:");
        List<Tarea> alta = sistema.obtenerTareasPorPrioridad(5);
        for (Tarea t : alta) System.out.println(t);
        System.out.println("\n>> Tareas con prioridad 1:");
        List<Tarea> baja = sistema.obtenerTareasPorPrioridad(1);
        for (Tarea t : baja) System.out.println(t);
        System.out.println("\n>> Eliminar tarea con ID 6:");
        sistema.eliminarTarea(6);
        sistema.eliminarTarea(6);
        System.out.println("\n>> Estado final de la lista:");
        sistema.listarTareas();
    }
}
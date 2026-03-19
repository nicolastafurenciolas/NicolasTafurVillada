import java.util.ArrayList;
import java.util.List;

// Punto 4 - caso aplicado de diseño con ArrayList
// codigo de estudiante 67194 | a=9, b=4, c=7
// representacion del sistema de turnos usando List respaldado por ArrayList

public class Punto4 {

    public static void main(String[] args) {

        // la representacion propuesta es List<Integer> respaldada por ArrayList<Integer>
        // esto permite usar la interfaz general de List pero con el rendimiento de ArrayList
        List<Integer> turnos = new ArrayList<>();

        // registrar un nuevo turno al final -> turnos.add(turno)
        // costo O(1) amortizado, se agrega en la siguiente posicion libre del arreglo interno
        // no hay desplazamiento de elementos
        turnos.add(101);
        turnos.add(102);
        turnos.add(103);
        turnos.add(104);
        turnos.add(105);
        turnos.add(106);
        System.out.println("turnos registrados -> " + turnos);

        // consultar el turno en posicion k -> turnos.get(k)
        // costo O(1), acceso directo por indice al arreglo interno, sin busqueda
        int k = 2;
        System.out.println("consultar posicion k=" + k + " -> " + turnos.get(k));

        // cancelar un turno por valor -> turnos.remove(Integer.valueOf(turno))
        // costo O(n), hace busqueda lineal hasta encontrar el valor y luego desplaza
        // los elementos posteriores una posicion a la izquierda
        turnos.remove(Integer.valueOf(103));
        System.out.println("tras cancelar turno 103 -> " + turnos);

        // mover un turno de posicion i a posicion j -> turnos.add(j, turnos.remove(i))
        // costo O(n), el remove desplaza elementos a la izquierda y el add los desplaza
        // a la derecha, ambas operaciones son O(n) en el peor caso
        int de = 1, a = 3;
        int turnoMovido = turnos.get(de);
        turnos.add(a, turnos.remove(de));
        System.out.println("tras mover posicion " + de + " a " + a + " (turno " + turnoMovido + ") -> " + turnos);

        // procesar los primeros m turnos eliminandolos uno a uno desde el inicio
        // costo total O(m*n), cada remove(0) desplaza todos los elementos restantes
        // remove(0) es el peor caso en ArrayList porque mueve absolutamente todos los demas
        int m = 2;
        System.out.println("procesando los primeros " + m + " turnos desde el inicio");
        for (int t = 0; t < m; t++) {
            int atendido = turnos.remove(0);
            System.out.println("  atendido " + atendido + " | desplazo " + turnos.size() + " elementos | restantes -> " + turnos);
        }

        System.out.println();

        // cuello de botella con 200000 elementos y 80000 procesos del inicio
        // cada remove(0) desplaza todos los elementos restantes
        // en la primera llamada se mueven ~200000, en la segunda ~199999, y asi
        // la suma aproximada es 200000+199999+...+120001 = cerca de 12800 millones de operaciones
        // esto hace que el costo total sea O(m*n) lo que es cuadratico y muy ineficiente
        System.out.println("cuello de botella con n=200000 y m=80000 procesos del inicio");
        System.out.println("  costo total aprox = suma de 120001 hasta 200000 = ~12800 millones de desplazamientos");
        System.out.println("  eso es O(m*n) lo que en escala real hace el sistema inutilizable");

        System.out.println();

        // estrategia para reducir el cuello de botella: puntero logico de inicio
        // en lugar de eliminar fisicamente el primer elemento con remove(0),
        // se mantiene un entero 'inicio' que apunta al primer turno activo
        // procesar un turno solo incrementa inicio en 1, sin mover ningun elemento
        // el costo cae de O(n) a O(1) por cada procesamiento
        // cuando inicio supera un umbral se puede compactar la lista ocasionalmente
        List<Integer> demoPuntero = new ArrayList<>();
        for (int t = 200; t <= 205; t++) demoPuntero.add(t);
        int inicio = 0;
        System.out.println("demo estrategia puntero logico");
        System.out.println("lista fisica -> " + demoPuntero + "  inicio=" + inicio);
        for (int t = 0; t < 3; t++) {
            int atendido = demoPuntero.get(inicio++);
            System.out.println("  atendido " + atendido
                    + " | inicio avanza a " + inicio
                    + " | lista logica -> " + demoPuntero.subList(inicio, demoPuntero.size())
                    + " | costo O(1) sin desplazamientos");
        }
    }
}

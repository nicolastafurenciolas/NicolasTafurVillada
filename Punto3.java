import java.util.ArrayList;

// Punto 3 - correccion de codigo y analisis tecnico
// codigo de estudiante 67194
// a=9, b=4, c=7

public class Punto3 {

    static int a = 9, b = 4, c = 7;

    // insertarOrdenado corregido
    // el metodo original usaba datos.set(i, x) lo cual reemplaza el elemento en
    // esa posicion en lugar de insertar, perdiendo el valor que estaba ahi
    // ademas si x es mayor que todos los elementos, i llega a datos.size() y set()
    // lanza IndexOutOfBoundsException porque ese indice no existe
    // la correccion es usar datos.add(i, x) que inserta desplazando los elementos
    // y funciona bien incluso cuando i es igual al tamanio de la lista
    // complejidad del metodo corregido: O(n)
    static void insertarOrdenado(ArrayList<Integer> datos, int x) {
        int i = 0;
        while (i < datos.size() && datos.get(i) < x) {
            i++;
        }
        datos.add(i, x);
    }

    // eliminarNegativos corregido
    // el metodo original usaba un for con i++, despues de hacer remove(i) el elemento
    // que estaba en i+1 se mueve a la posicion i pero el for ya incrementa i y lo salta
    // si hay dos negativos consecutivos el segundo nunca se evalua y queda en la lista
    // la correccion es usar while y solo incrementar i cuando no se elimina nada,
    // asi el elemento que se desplazo a la posicion i se evalua en la siguiente iteracion
    // complejidad: O(n) promedio, O(n^2) si todos los elementos son negativos
    static void eliminarNegativos(ArrayList<Integer> datos) {
        int i = 0;
        while (i < datos.size()) {
            if (datos.get(i) < 0) {
                datos.remove(i);
                // no se incrementa i porque el elemento siguiente ahora ocupa esta posicion
            } else {
                i++;
            }
        }
    }

    public static void main(String[] args) {

        // demostrar que insertarOrdenado funciona correctamente
        ArrayList<Integer> lista1 = new ArrayList<>();
        lista1.add(1); lista1.add(5); lista1.add(10); lista1.add(15);
        System.out.println("lista ordenada inicial -> " + lista1);

        insertarOrdenado(lista1, a); // insertar 9
        System.out.println("despues insertarOrdenado(" + a + ") -> " + lista1);
        // el 9 debe quedar entre el 5 y el 10

        insertarOrdenado(lista1, 20); // insertar valor mayor que todos
        System.out.println("despues insertarOrdenado(20) -> " + lista1);
        // el 20 se agrega al final sin lanzar excepcion

        System.out.println();

        // traza de eliminarNegativos sobre la lista personalizada [a, -b, c, -(a+b), 2a, -1, b]
        ArrayList<Integer> lista2 = new ArrayList<>();
        lista2.add(a);        //  9
        lista2.add(-b);       // -4
        lista2.add(c);        //  7
        lista2.add(-(a+b));   // -13
        lista2.add(2*a);      //  18
        lista2.add(-1);       // -1
        lista2.add(b);        //  4

        System.out.println("lista inicial -> " + lista2);
        System.out.println();
        System.out.printf("%-5s %-5s %-10s %-22s %s%n",
                "paso", "i", "elem[i]", "negativo -> accion", "estado actual");
        System.out.println("-".repeat(68));

        // traza paso a paso del metodo corregido
        int i = 0, paso = 0;
        ArrayList<Integer> traza = new ArrayList<>(lista2);
        while (i < traza.size()) {
            int elem = traza.get(i);
            boolean neg = elem < 0;
            String accion = neg ? "si -> remove(" + i + ")" : "no -> i++";
            // se imprime el estado antes de modificar
            System.out.printf("%-5d %-5d %-10d %-22s %s%n",
                    paso, i, elem, accion, traza);
            if (neg) {
                traza.remove(i);
            } else {
                i++;
            }
            paso++;
        }

        System.out.println();
        System.out.println("lista final -> " + traza);
        System.out.println("eliminados -> -" + b + ", -" + (a+b) + ", -1");

        // verificacion usando el metodo real
        ArrayList<Integer> verificacion = new ArrayList<>(lista2);
        eliminarNegativos(verificacion);
        System.out.println("verificacion con el metodo -> " + verificacion);
        System.out.println("coincide con la traza -> " + traza.equals(verificacion));
    }
}

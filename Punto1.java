import java.util.ArrayList;
import java.util.List;

// Punto 1 - analisis de algoritmos sobre listas dinamicas
// codigo de estudiante 67194 | a=9, b=4, c=7
// los tres metodos son los del enunciado del parcial, sin modificaciones

public class Punto1 {

    // contarMayores - complejidad O(n)
    // el bucle recorre exactamente n elementos, uno por iteracion
    // datos.get(i) es O(1) en ArrayList porque accede directamente al arreglo interno
    // en el peor caso (ningun elemento mayor o todos mayores) se recorren los n elementos
    // no hay bucles anidados ni busquedas adicionales, escala linealmente
    static int contarMayores(List<Integer> datos, int umbral) {
        int c = 0;
        for (int i = 0; i < datos.size(); i++) {
            if (datos.get(i) > umbral) {
                c++;
            }
        }
        return c;
    }

    // insertarSiNoExiste - complejidad O(n)
    // contains() hace busqueda lineal recorriendo hasta n elementos -> O(n)
    // si el elemento no existe, add(0, x) desplaza todos los n elementos a la derecha -> O(n)
    // en el peor caso ambas operaciones ocurren secuencialmente: O(n) + O(n) = O(n)
    // la constante es mayor que contarMayores porque combina busqueda y desplazamiento
    static void insertarSiNoExiste(ArrayList<Integer> datos, int x) {
        if (!datos.contains(x)) {
            datos.add(0, x);
        }
    }

    // depurarDuplicados - complejidad O(n^2)
    // el bucle externo itera hasta n veces, el interno hasta n-i-1
    // la suma de esas iteraciones es n*(n-1)/2, lo que da comportamiento cuadratico
    // ademas cada remove(j) desplaza los elementos posteriores -> costo adicional O(n)
    // el j-- compensa que al eliminar, el siguiente elemento ocupa la posicion j,
    // sin ese ajuste se saltarian duplicados consecutivos
    static void depurarDuplicados(ArrayList<Integer> datos) {
        for (int i = 0; i < datos.size(); i++) {
            for (int j = i + 1; j < datos.size(); j++) {
                if (datos.get(i).equals(datos.get(j))) {
                    datos.remove(j);
                    j--;
                }
            }
        }
    }

    public static void main(String[] args) {

        int a = 9, b = 4, c = 7;

        System.out.println("a=" + a + " b=" + b + " c=" + c);
        System.out.println();

        // demo contarMayores con umbral=a=9
        // crea una lista con valores personalizados
        ArrayList<Integer> lista1 = new ArrayList<>();
        lista1.add(a + 2);    // 11
        lista1.add(b + 4);    // 8
        lista1.add(a + b);    // 13
        lista1.add(a - b);    // 5
        lista1.add(2*a + b);  // 22
        lista1.add(2*b + 1);  // 9
        int umbral = a; // 9
        int mayores = contarMayores(lista1, umbral);
        System.out.println("contarMayores con lista=" + lista1 + " umbral=" + umbral);
        System.out.println("  resultado -> " + mayores + " elementos mayores que " + umbral);
        System.out.println("  complejidad -> O(n), un solo recorrido de " + lista1.size() + " elementos, get(i) es O(1)");
        System.out.println();

        // demo insertarSiNoExiste
        // primero intenta insertar un valor que ya existe (no debe cambiar la lista)
        // luego inserta uno que no existe (debe agregarse al inicio con desplazamiento)
        ArrayList<Integer> lista2 = new ArrayList<>();
        lista2.add(5); lista2.add(10); lista2.add(15); lista2.add(20);
        System.out.println("insertarSiNoExiste con lista=" + lista2);

        insertarSiNoExiste(lista2, 10); // ya existe, no debe insertar
        System.out.println("  insertar 10 (ya existe) -> " + lista2 + " [sin cambio]");

        insertarSiNoExiste(lista2, a); // 9 no existe, se inserta al inicio
        System.out.println("  insertar " + a + " (no existe) -> " + lista2 + " [insertado al inicio con " + (lista2.size()-1) + " desplazamientos]");
        System.out.println("  complejidad -> O(n): contains O(n) + add(0,x) O(n)");
        System.out.println("  add(0,x) desplaza n elementos a la derecha; add(x) al final no desplaza nada -> O(1) amortizado");
        System.out.println();

        // demo depurarDuplicados
        // lista con varios duplicados para mostrar cuantos se eliminan
        ArrayList<Integer> lista3 = new ArrayList<>();
        lista3.add(a); lista3.add(b); lista3.add(a); lista3.add(c); lista3.add(b); lista3.add(a);
        System.out.println("depurarDuplicados con lista=" + lista3);
        int tamAntes = lista3.size();
        depurarDuplicados(lista3);
        System.out.println("  resultado -> " + lista3 + " [elimino " + (tamAntes - lista3.size()) + " duplicados]");
        System.out.println("  complejidad -> O(n^2): bucles anidados con n*(n-1)/2 comparaciones");
        System.out.println();

        // caso especial: todos los elementos iguales -> n-1 eliminaciones
        // no basta con decir 'dos ciclos anidados' porque el tamano de la lista
        // cambia durante la ejecucion y remove(j) cuesta O(n) adicional por desplazamiento
        int n = 5;
        ArrayList<Integer> todosIguales = new ArrayList<>();
        for (int t = 0; t < n; t++) todosIguales.add(a);
        System.out.println("depurarDuplicados con todos iguales: lista=" + todosIguales + " (n=" + n + ")");
        depurarDuplicados(todosIguales);
        System.out.println("  resultado -> " + todosIguales);
        System.out.println("  eliminaciones -> " + (n - todosIguales.size()) + " (exactamente n-1=" + (n-1) + ")");
        System.out.println("  el tamano decrece en cada remove, hay un efecto adicional de desplazamiento interno");
        System.out.println();

        // orden de escalabilidad de mejor a peor
        System.out.println("orden de mejor a peor escalabilidad para n grande");
        System.out.println("  1 contarMayores     O(n)   - un recorrido, sin operaciones estructurales");
        System.out.println("  2 insertarSiNoExiste O(n)  - mismo orden pero con constante mayor (contains + add al inicio)");
        System.out.println("  3 depurarDuplicados  O(n^2) - bucles anidados, impracticable para n grande");
    }
}

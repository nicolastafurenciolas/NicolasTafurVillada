import java.util.ArrayList;

// Ejercicio practico - operaciones combinadas sobre ArrayList
// codigo de estudiante 67194
// a=9, b=4, c=7

public class EjercicioPractico {

    static void estado(String op, ArrayList<Integer> lista) {
        System.out.println(op + " -> " + lista);
    }

    public static void main(String[] args) {

        int a = 9, b = 4, c = 7;

        // lista inicial de 8 enteros construida con los valores personalizados
        // [a, b, c, a+b, a-b, a*b, 2a+b, 2b+a]
        ArrayList<Integer> lista = new ArrayList<>();
        lista.add(a);        // 9
        lista.add(b);        // 4
        lista.add(c);        // 7
        lista.add(a + b);    // 13
        lista.add(a - b);    // 5
        lista.add(a * b);    // 36
        lista.add(2*a + b);  // 22
        lista.add(2*b + a);  // 17

        System.out.println("a=" + a + " b=" + b + " c=" + c);
        estado("inicial                       [8 elem]", lista);
        System.out.println();

        // op 1: add(2, c+1) = add(2, 8)
        // inserta 8 en indice 2, los elementos de la posicion 2 en adelante se mueven a la derecha
        // desplaza 6 elementos | insercion en medio | O(n)
        lista.add(2, c + 1);
        estado("op1 add(2," + (c+1) + ")  6 despl der  O(n) ", lista);

        // op 2: add(a+b) = add(13) al final
        // agrega 13 en la siguiente posicion libre, sin mover ningun elemento existente
        // 0 desplazamientos | insercion al final | O(1) amortizado
        lista.add(a + b);
        estado("op2 add(" + (a+b) + ") al final  0 despl  O(1)", lista);

        // op 3: remove(0)
        // elimina el elemento en indice 0 (valor 9), luego todos los demas se desplazan a la izquierda
        // este es el peor caso de remove en ArrayList porque mueve absolutamente todos los elementos
        // desplaza 9 elementos | eliminacion inicio (peor caso) | O(n)
        lista.remove(0);
        estado("op3 remove(0)  9 despl izq  O(n)       ", lista);

        // op 4: remove(Integer.valueOf(a-b)) = remove(val=5)
        // busqueda lineal hasta encontrar el primer 5 (indice 4), luego desplaza los siguientes
        // desplaza 4 elementos | busqueda lineal + eliminacion | O(n)
        lista.remove(Integer.valueOf(a - b));
        estado("op4 remove(val=" + (a-b) + ")  4 despl izq  O(n)  ", lista);

        // op 5: set(1, b*c) = set(1, 28)
        // reemplaza el valor en la posicion 1 con 28, acceso directo sin busqueda ni desplazamiento
        // 0 desplazamientos | modificacion sin cambio estructural | O(1)
        lista.set(1, b * c);
        estado("op5 set(1," + (b*c) + ")  0 despl  O(1)            ", lista);

        // op 6: add(3, a+c) = add(3, 16)
        // inserta 16 en el indice 3, los elementos desde ahi hasta el final se desplazan a la derecha
        // desplaza 5 elementos | insercion en medio | O(n)
        lista.add(3, a + c);
        estado("op6 add(3," + (a+c) + ")  5 despl der  O(n) ", lista);

        System.out.println();
        System.out.println("lista final -> " + lista);
        System.out.println("desplazamientos -> 6+0+9+4+0+5 = 24 en total");
        System.out.println();

        // la operacion mas costosa fue op3 remove(0)
        // en ese momento la lista tenia 10 elementos y eliminar el primero obligo
        // a que los 9 restantes se desplazaran todos a la izquierda para llenar el hueco
        // aunque remove(0) y add(2,8) de la op1 son ambas O(n), el remove(0) actuo sobre
        // una lista mas grande (10 vs 8) y ademas eliminar al inicio siempre es el peor
        // caso porque no hay posicion que obligue a mover mas elementos que la posicion 0
        // un ArrayList no es la estructura ideal para eliminar frecuentemente del frente
        System.out.println("operacion mas costosa: op3 remove(0)");
        System.out.println("  lista tenia 10 elementos, se desplazaron 9, el maximo de todas las operaciones");
        System.out.println("  eliminar en indice 0 es el peor caso de remove en ArrayList");
    }
}

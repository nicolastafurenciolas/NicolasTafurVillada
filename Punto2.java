import java.util.ArrayList;

// Punto 2 - traza personalizada sobre ArrayList
// codigo de estudiante 67194
// a=9, b=4, c=(9+2*4)%10=7

public class Punto2 {

    static int a = 9, b = 4, c = 7;

    static void estado(String op, ArrayList<Integer> L) {
        System.out.println(op + " -> " + L);
    }

    public static void main(String[] args) {

        // construir L0 = [a+2, b+4, a+b, |a-b|+1, 2a+b, 2b+1]
        ArrayList<Integer> L = new ArrayList<>();
        L.add(a + 2);            // 11
        L.add(b + 4);            // 8
        L.add(a + b);            // 13
        L.add(Math.abs(a-b)+1);  // 6
        L.add(2*a + b);          // 22
        L.add(2*b + 1);          // 9

        System.out.println("a=" + a + " b=" + b + " c=" + c);
        estado("estado inicial               ", L);
        System.out.println();

        // op 1: add(1, c+7) = add(1, 14)
        // inserta 14 en indice 1, empuja los elementos 1 al 5 una posicion a la derecha
        // 5 desplazamientos | tipo insercion | costo O(n)
        L.add(1, c + 7);
        estado("op1 add(1," + (c+7) + ")  5 despl der insercion O(n)", L);

        // op 2: remove(Integer.valueOf(a+b)) = remove(val=13)
        // busqueda lineal del valor 13, lo encuentra en indice 3
        // luego desplaza 3 elementos a la izquierda
        // 3 desplazamientos | tipo busqueda lineal + eliminacion | costo O(n)
        L.remove(Integer.valueOf(a + b));
        estado("op2 remove(val=" + (a+b) + ")  3 despl izq busq.lineal+elim O(n)", L);

        // op 3: add(0, a*b) = add(0, 36)
        // inserta al inicio, el peor caso para ArrayList porque desplaza todos los elementos
        // 6 desplazamientos | tipo insercion | costo O(n)
        L.add(0, a * b);
        estado("op3 add(0," + (a*b) + ")  6 despl der insercion inicio O(n)", L);

        // op 4: set((c%3)+1, 2*a+2*b) = set(2, 26)
        // c%3 = 7%3 = 1, entonces indice = 1+1 = 2
        // set no mueve ningun elemento, solo reemplaza el valor en esa posicion
        // 0 desplazamientos | tipo modificacion sin cambio estructural | costo O(1)
        int idxSet = (c % 3) + 1;
        int valSet = 2*a + 2*b;
        L.set(idxSet, valSet);
        estado("op4 set(" + idxSet + "," + valSet + ")  0 despl modificacion O(1)", L);

        // op 5: if (L.contains(b+4)) -> contains(8)
        // contains hace busqueda lineal sobre toda la lista
        // si encuentra el 8 ejecuta remove(2): elimina por indice y desplaza 4 elementos
        // 4 desplazamientos | tipo busqueda lineal + eliminacion | costo O(n)
        int buscar = b + 4;
        if (L.contains(buscar)) {
            L.remove(2);
            estado("op5 contains(" + buscar + ")=true remove(2)  4 despl izq O(n)", L);
        } else {
            L.add(L.size(), buscar);
            estado("op5 contains(" + buscar + ")=false add al final  0 despl O(1)", L);
        }

        // op 6: add(L.size()/2, a-b) = add(3, 5)
        // L.size()=6, 6/2=3, inserta 5 en posicion 3
        // desplaza los 3 elementos de esa posicion en adelante a la derecha
        // 3 desplazamientos | tipo insercion | costo O(n)
        int mitad = L.size() / 2;
        int val6 = a - b;
        L.add(mitad, val6);
        estado("op6 add(" + mitad + "," + val6 + ")  3 despl der insercion O(n)", L);

        System.out.println();
        System.out.println("lista final -> " + L);
        System.out.println("desplazamientos por operacion -> 5 + 3 + 6 + 0 + 4 + 3 = 21 en total");
    }
}

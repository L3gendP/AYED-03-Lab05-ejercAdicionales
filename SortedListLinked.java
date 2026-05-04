import java.util.LinkedList;

public class SortedListLinked<T extends Comparable<T>> extends LinkedList<T> {

    public void insertOrden(T x) {
        int i = 0;
        for (T item : this) {
            if (x.compareTo(item) <= 0) {
                add(i, x);
                return;
            }
            i++;
        }
        add(x); // Va al final si es el mayor
    }

    public static void main(String[] args) {
        SortedListLinked<Integer> lista = new SortedListLinked<>();

        // Insertando prioridades de tareas
        lista.insertOrden(5);
        lista.insertOrden(2);
        lista.insertOrden(8);
        lista.insertOrden(1);
        lista.insertOrden(4);

        System.out.println("Lista ordenada por prioridad: " + lista);
    }
}
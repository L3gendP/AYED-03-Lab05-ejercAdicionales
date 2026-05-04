import java.util.Random;

// Clase Cancion
class Cancion {
    String titulo, artista;
    int duracionSeg;

    public Cancion(String titulo, String artista, int duracionSeg) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracionSeg = duracionSeg;
    }

    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracionSeg() { return duracionSeg; }

    @Override
    public String toString() {
        return "\"" + titulo + "\" - " + artista + " (" + duracionSeg + "s)";
    }
}

// Nodo doble
class NodeDoble<T> {
    T dato;
    NodeDoble<T> next, prev;

    public NodeDoble(T dato) {
        this.dato = dato;
    }
}

// Cola de Reproduccion
class ColaReproduccion<T> {
    private NodeDoble<T> cabeza, cola, actual;
    private int size;

    public void agregarCancion(T cancion) {
        NodeDoble<T> nuevo = new NodeDoble<>(cancion);
        if (cabeza == null) {
            cabeza = cola = actual = nuevo;
        } else {
            nuevo.prev = cola;
            cola.next = nuevo;
            cola = nuevo;
        }
        size++;
    }

    public T reproducirSiguiente() {
        if (actual != null && actual.next != null) {
            actual = actual.next;
            return actual.dato;
        }
        System.out.println("Ya estás en la última canción.");
        return actual != null ? actual.dato : null;
    }

    public T reproducirAnterior() {
        if (actual != null && actual.prev != null) {
            actual = actual.prev;
            return actual.dato;
        }
        System.out.println("Ya estás en la primera canción.");
        return actual != null ? actual.dato : null;
    }

    public void mezclar() {
        // Guardar nodos en array
        Object[] nodos = new Object[size];
        NodeDoble<T> temp = cabeza;
        for (int i = 0; i < size; i++) {
            nodos[i] = temp.dato;
            temp = temp.next;
        }

        // Fisher-Yates shuffle
        Random rand = new Random();
        for (int i = size - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            Object aux = nodos[i];
            nodos[i] = nodos[j];
            nodos[j] = aux;
        }

        // Reconstruir lista
        cabeza = cola = null;
        size = 0;
        for (Object dato : nodos) {
            agregarCancion((T) dato);
        }
        actual = cabeza;
    }

    public void mostrarCola() {
        NodeDoble<T> temp = cabeza;
        System.out.println("\n=== Cola de Reproducción ===");
        while (temp != null) {
            if (temp == actual)
                System.out.println("  ► " + temp.dato + " [ACTUAL]");
            else
                System.out.println("    " + temp.dato);
            temp = temp.next;
        }
    }

    public int duracionTotal() {
        int total = 0;
        NodeDoble<T> temp = cabeza;
        while (temp != null) {
            if (temp.dato instanceof Cancion)
                total += ((Cancion) temp.dato).getDuracionSeg();
            temp = temp.next;
        }
        return total;
    }
}

// Programa principal
public class SpotifyQueue {
    public static void main(String[] args) {
        ColaReproduccion<Cancion> cola = new ColaReproduccion<>();

        // Agregar 6 canciones
        cola.agregarCancion(new Cancion("Blinding Lights", "The Weeknd", 200));
        cola.agregarCancion(new Cancion("Shape of You", "Ed Sheeran", 234));
        cola.agregarCancion(new Cancion("Stay", "Kid Laroi", 141));
        cola.agregarCancion(new Cancion("Levitating", "Dua Lipa", 203));
        cola.agregarCancion(new Cancion("Montero", "Lil Nas X", 137));

        // Mostrar cola inicial
        System.out.println("Cola inicial:");
        cola.mostrarCola();

        // Avanzar 3 canciones
        System.out.println("\n--- Avanzando canciones ---");
        for (int i = 0; i < 3; i++) {
            Cancion c = cola.reproducirSiguiente();
            System.out.println("Reproduciendo: " + c);
        }

        // Retroceder 1
        System.out.println("\n--- Retrocediendo ---");
        Cancion anterior = cola.reproducirAnterior();
        System.out.println("Reproduciendo: " + anterior);

        // Mezclar
        System.out.println("\n--- Mezclando cola ---");
        cola.mezclar();
        cola.mostrarCola();

        // Duración total
        int total = cola.duracionTotal();
        int min = total / 60;
        int seg = total % 60;
        System.out.printf("\nDuración total: ", min, seg);
    }
}
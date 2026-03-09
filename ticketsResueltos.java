import java.time.LocalDate;

public class ticketsResueltos {

    // Atributos
    private nodoTiquete primero;
    // Métodos

    // Constructor
    public ticketsResueltos() {
        this.primero = null; // Como toda estructura debe nacer vacía, este dato nace null.
    }

    // Getters
    public nodoTiquete getPrimero() {
        return primero;
    }

    // Setters
    public void setPrimero(nodoTiquete primero) {
        this.primero = primero;
    }

    // Operaciones
    public void insertarNodoInicio(ticket tiquete){
        nodoTiquete nuevo = new nodoTiquete(tiquete);
        nuevo.setSiguiente(primero); // Preservar la lista mediante la conservación de la referncia al 1ro.
        setPrimero(nuevo); // Inserción del nuevo nodo como primero de la lista.
    }

    private boolean estaVacia(){
        return primero == null;
    }

    public void insertarNodoFinal(ticket tiquete){
        nodoTiquete nuevo = new nodoTiquete(tiquete);
        if (primero == null){
            setPrimero(nuevo);
            return;
        }
        nodoTiquete temp = primero;
        while (temp.getSiguiente() != null){
            temp = temp.getSiguiente(); // Pasar la referencia de temp al siguiente nodo.
        }
        temp.setSiguiente(nuevo); // Ponerle al último nodo el nuevo como siguiente.
    }

    public ticket buscar(String nombre){
        if (estaVacia()){
            System.out.println("La lista está vacía.\n");
            return null;
        }
        nodoTiquete temp = primero;
        while (temp!= null && !temp.getTiquete().getNombre().equals(nombre)){
            temp = temp.getSiguiente(); // Pasar la referencia de temp al siguiente nodo.
        }
        if (temp == null){
            System.out.println("El ticket no se encontró en la lista.\n");
        }
        else {
            System.out.println("El ticket se encontró en la lista.\n");
        }
        return temp.getTiquete();
    }

    public void mostrarLista() {
        if (estaVacia()) {
            System.out.println("La lista está vacía.\n");
            return;
        }
        nodoTiquete temp = primero;
        while (temp != null) {
            System.out.println(temp); // Imprimir temp.
            temp = temp.getSiguiente(); // Pasar la referencia de temp al siguiente nodo.
        }
    }
    public nodoTiquete eliminar(String nombre) {
        if (estaVacia()) {
            System.out.println("La lista está vacía.\n");
            return null;
        }
        nodoTiquete temp = primero;
        nodoTiquete anteriorTemp = temp;
        while (temp != null && !temp.getTiquete().getNombre().equals(nombre)) {
            anteriorTemp = temp; // Poner "al día" al anterior con respecto al temporal antes de moverlo.
            temp = temp.getSiguiente(); // Pasar la referencia de temp al siguiente nodo.
        }
        if (temp == null){
            System.out.println("El ticket no se encontró en la lista.\n");
        }
        else {
            System.out.println("El ticket se encontró en la lista.\n");
            anteriorTemp.setSiguiente(temp.getSiguiente()); // Conectando al anterior del temporal con su siguiente.
        }
        return temp;
    }
}
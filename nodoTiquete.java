public class nodoTiquete {

    // Atributos
    private ticket tiquete;
    private nodoTiquete siguiente;

    // Métodos
    // Constructor
    public nodoTiquete (ticket tiquete){
        this.tiquete = tiquete;
        this.siguiente = null; // Como este dato nunca se puede saber de antemano, siguiente nace null.
    }

    // Getters

    public ticket getTiquete() {
        return tiquete;
    }

    public nodoTiquete getSiguiente() {
        return siguiente;
    }

    // Setters
    public void setTiquete(ticket tiquete) {
        this.tiquete = tiquete;
    }

    public void setSiguiente(nodoTiquete siguiente) {
        this.siguiente = siguiente;
    }

    // to String()

    @Override
    public String toString() {
        return "- nodoTiquete -" + '\n' +
                " Nombre:" + tiquete + '\n' +
                  tiquete.toString();
    }
}
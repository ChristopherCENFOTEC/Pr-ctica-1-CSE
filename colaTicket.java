import java.time.LocalDate;
import java.util.ArrayList;

public class colaTicket {

    //Atrtibutos
    private ArrayList<ticket> colaTiquetes;


    //Metodos
    //Constructor
    public colaTicket(){
        colaTiquetes = new ArrayList<>();
    }

    //Operaciones
    private boolean estaVacia(){
        return colaTiquetes.isEmpty();
    }


    public void insertar(String nombre, int id, String descripcion, LocalDate fechaCrea, int cantidad, LocalDate fechaResol, byte prioridad){
        // Recorrer la estructura y hacer la inserción en el lugar adecuado.
        ticket tiquete = new ticket(nombre, id, descripcion, fechaCrea, cantidad, fechaResol, prioridad);
        int i;
        for(i = 0; i < colaTiquetes.size(); i++){
            if(prioridad > colaTiquetes.get(i).getPrioridad()) break;
        }
        colaTiquetes.add(i, tiquete);
    }

    public ticket remover(){
        if(estaVacia()){
            System.out.println("La cola está vacía. \n");
            return null;
        }
        return colaTiquetes.removeFirst();
    }

    public ticket verFrente(){
        if(estaVacia()){
            System.out.println("La cola está vacía. \n");
            return null;
        }
        return colaTiquetes.getFirst();        }
}
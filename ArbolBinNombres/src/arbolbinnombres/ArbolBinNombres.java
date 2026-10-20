package arbolbinnombres;
 
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
 
 
class Nodo {
    String nombre;
    int expediente;
    Nodo izquierda;
    Nodo derecha;
    public Nodo (String nombre, int expediente) {
        this.expediente = expediente;
        this.nombre = nombre;
        this.izquierda = null;
        this.derecha = null;
    }
}
class ArbolBinario {
    Nodo raiz;
    public ArbolBinario() {
        this.raiz = null;
    }
    public void insertar(String nombre, int expediente){
        raiz = insertarRecursivo(raiz, nombre, expediente);
    }
    private Nodo insertarRecursivo(Nodo nodo, String nombre, int expediente) {
        if (nodo == null) {
            return new Nodo(nombre, expediente);
        }
        if (nodo.nombre.compareTo(nombre) < 0){
            nodo.izquierda = insertarRecursivo(nodo.izquierda, nombre, expediente);
        } else if (nodo.nombre.compareTo(nombre) > 0){
            nodo.derecha = insertarRecursivo(nodo.derecha, nombre, expediente);
        }
        return nodo;
    }
    public void preOrden() {
        preOrdenRecursivo(raiz);
    }
    private void preOrdenRecursivo(Nodo nodo){
        if (nodo != null) {
            System.out.println(nodo.expediente + " ");
            preOrdenRecursivo(nodo.izquierda);
            preOrdenRecursivo(nodo.derecha);
        }
    }
    public void inOrden(){
        inOrdenRecursivo(raiz);
    }
    private void inOrdenRecursivo(Nodo nodo) {
        if (nodo != null){
            inOrdenRecursivo(nodo.izquierda);
            System.out.println(nodo.expediente + " ");
            inOrdenRecursivo(nodo.derecha);
        }
    }
}
 
public class ArbolBinNombres {
    public static void main(String[] args) {
     List<String>  nombre = new ArrayList();
    nombre.add("Alan Aldama Andre");
    nombre.add("Julián Tellez Rodríguez");
    nombre.add("pedrito Tamallo Pato");
    nombre.add("Ana Laura Flores");
     
     
    
        }
    }
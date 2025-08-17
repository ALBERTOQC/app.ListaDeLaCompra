package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.compartir_lista;

//Clase modelo de datos.
public class Contactos {
    String id ;
    String nombre;
    String numeroContacto;

    public Contactos(String id, String nombre, String numeroContacto) {
        this.id = id;
        this.nombre = nombre;
        this.numeroContacto = numeroContacto;
    }

    public String getNumeroContacto() {
        return numeroContacto;
    }

    public void setNumeroContacto(String numeroContacto) {
        this.numeroContacto = numeroContacto;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

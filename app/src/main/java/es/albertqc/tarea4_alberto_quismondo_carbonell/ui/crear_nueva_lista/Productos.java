package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.crear_nueva_lista;

/*
* Esta clase define el modelo de un producto con los atributos básicos
* Esta clase es la que usaremos para representar cada producto en la lista.
 */
public class Productos {
    String nombre;
    String descripcion;
    byte[] imagen;
    double precio;

    public Productos(String nombre, String descripcion, byte[]  imagen, double precio) {

        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagen = imagen;
        this.precio = precio;
    }
    public Productos() {
    }

    public String getNombre() {

        return nombre;
    }

    public void setNombre(String nombre) {

        this.nombre = nombre;
    }

    public String getDescripcion() {

        return descripcion;
    }

    public void setDescripcion(String descripcion) {

        this.descripcion = descripcion;
    }

    public  byte[]  getImagen() {

        return imagen;
    }

    public void setImagen( byte[]  imagen) {

        this.imagen = imagen;
    }

    public double getPrecio() {

        return precio;
    }

    public void setPrecio(double precio) {

        this.precio = precio;
    }

}

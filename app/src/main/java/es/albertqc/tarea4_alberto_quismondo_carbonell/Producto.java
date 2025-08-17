package es.albertqc.tarea4_alberto_quismondo_carbonell;

public class Producto {
    private String nombre;
    private String descripcion;
    private String imagen;
    private double precio;
    private int cantidad; // Nueva propiedad

    public Producto(String nombre, String descripcion, String imagen, double precio) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagen = imagen;
        this.precio = precio;
        this.cantidad = 0; // Cantidad inicial
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getImagen() {
        return imagen;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}



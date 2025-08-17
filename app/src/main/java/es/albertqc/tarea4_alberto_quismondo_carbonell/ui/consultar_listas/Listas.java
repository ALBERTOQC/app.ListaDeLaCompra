package es.albertqc.tarea4_alberto_quismondo_carbonell.ui.consultar_listas;

//Es el modelo que representa una lista con nombre y fecha.
public class Listas {
    String nombreLista;
    String fecha;

    public Listas(String nombreLista, String fecha) {
        this.nombreLista = nombreLista;
        this.fecha = fecha;
    }

    public String getNombreLista() {
        return nombreLista;
    }

    public void setNombreLista(String nombreLista) {
        this.nombreLista = nombreLista;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}

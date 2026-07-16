
package model;

public class ItemCarrito {

    private int idProducto;
    private String nombre;
    private double precio;
    private int cantidad;
    private String imagen;
    private String nombreRestaurante;
    private double calificacion;
    private int tiempoEntregaPromedio;
    private int idRestaurante;

    public ItemCarrito() {
    }

    public ItemCarrito(int idProducto, String nombre, double precio, int cantidad) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return precio * cantidad;
    }
    
    public String getImagen() {
    return imagen;
    }

    public void setImagen(String imagen) {
    this.imagen = imagen;
    }

    public String getNombreRestaurante() {
    return nombreRestaurante;
    }

    public void setNombreRestaurante(String nombreRestaurante) {
    this.nombreRestaurante = nombreRestaurante;
    }

    public double getCalificacion() {
    return calificacion;
    }

    public void setCalificacion(double calificacion) {
    this.calificacion = calificacion;
    }

    public int getTiempoEntregaPromedio() {
    return tiempoEntregaPromedio;
    }

    public void setTiempoEntregaPromedio(int tiempoEntregaPromedio) {
    this.tiempoEntregaPromedio = tiempoEntregaPromedio;
    }

    public int getIdRestaurante() {
        return idRestaurante;
    }

    public void setIdRestaurante(int idRestaurante) {
        this.idRestaurante = idRestaurante;
    }

}
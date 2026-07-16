package model;

public class Producto {

    private int idProducto;
    private String nombre;
    private String descripcion;
    private double precio;
    private int idCategoria;
    private int idRestaurante;
    private String imagen;
    private String nombreRestaurante;
    private String nombreCategoria;
    private double calificacion;
    private int tiempoEntregaPromedio;
    public Producto() {
    }

    public Producto(int idProducto, String nombre, String descripcion,
                    double precio, int idCategoria, int idRestaurante, String imagen) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.idCategoria = idCategoria;
        this.idRestaurante = idRestaurante;
        this.imagen = imagen;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public int getIdRestaurante() {
        return idRestaurante;
    }

    public void setIdRestaurante(int idRestaurante) {
        this.idRestaurante = idRestaurante;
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

    public String getNombreCategoria() {
    return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
    this.nombreCategoria = nombreCategoria;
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
}

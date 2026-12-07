package modelo;

public class CategoriaMovimiento {

    private int idCategoria;
    private String nombre;
    private String tipo;
    private String descripcion;
    private String estado;

    public CategoriaMovimiento() {
    }

    public CategoriaMovimiento(int idCategoria, String nombre, String tipo, String descripcion, String estado) {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public CategoriaMovimiento(String nombre, String tipo, String descripcion, String estado) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "CategoriaMovimiento{" + "idCategoria=" + idCategoria + ", nombre=" + nombre
                + ", tipo=" + tipo + ", estado=" + estado + '}';
    }
}
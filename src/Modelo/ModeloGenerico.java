package Modelo;

public interface ModeloGenerico <T, R>{
    public R agregar(T elemento);
    public R modificar(T elemento);
    public R eliminar(T elemento);
    public R listar();
    public R buscar(T elemento);
}

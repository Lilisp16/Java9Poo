package SistemaPedidosCafeteria;

public class Producto {


    // Su nombre, precio y la cantidad vendida
    String nombreProducto;
    double precio;
    int cantidadVendida;


    public Producto() {
    }


    public Producto(String nombreProducto, double precio) {
        this.nombreProducto = nombreProducto;
        this.precio = precio;
        this.cantidadVendida = 0;
    }

    //suma cantidad
    void venderProductos(int cantidad){
        cantidadVendida += cantidad;

    }

    void mostrarInfo(){
        System.out.println("Nombre Producto: " + nombreProducto + " Precio: " + precio + " Cantidad vendida: " + cantidadVendida);
    }
}

package SistemaPedidosCafeteria;

public class Pedido {

    int idPedido;
    Producto producto;
    int cantidadComprada;
    boolean entregado;


    public Pedido(){

    }

    public Pedido(int idPedido, Producto producto, int cantidadComprada) {
        this.idPedido = idPedido;
        this.producto = producto;
        this.cantidadComprada = cantidadComprada;
        this.entregado = false;
    }



    void entregarPedido(){

        if (!entregado){
            producto.venderProductos(cantidadComprada);
            entregado = true;
            System.out.println("Pedido " + idPedido + " Pedido entregado! ");
        }else {
            System.out.println("No hay pedido pendiente");
        }
    }

    double calcularTotal(){
        return cantidadComprada * producto.precio;
    }

    void infoPedido(){
        System.out.println(" Id: " +  idPedido + " Producto: " + producto.nombreProducto + " Cantidad: " + cantidadComprada+ " Total: " + calcularTotal() + " Entregado: " + entregado);
    }


}

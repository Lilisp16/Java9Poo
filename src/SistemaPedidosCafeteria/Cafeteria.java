package SistemaPedidosCafeteria;

import java.util.ArrayList;

public class Cafeteria {
    String nombreCafeteria;
    ArrayList<Pedido> listaPedidos;

    public Cafeteria(){
    }

    public Cafeteria(String nombreCafeteria) {
        this.nombreCafeteria = nombreCafeteria;
        this.listaPedidos = new ArrayList<>();
    }


    void agregarPedido(Pedido pedido){
        listaPedidos.add(pedido);
    }


    void mostararPedidosRegistrados(){
        System.out.println("Cafeteria " + nombreCafeteria + " : ");
        for (Pedido pedido: listaPedidos){
            pedido.infoPedido();
        }
    }

    double calulcarVentas(){
        double ventasTotales = 0;
        for(Pedido pedido: listaPedidos){
            if(pedido.entregado){
                ventasTotales += pedido.calcularTotal();
            }
        }
        return ventasTotales;
    }

    void mostrarVentasTotales(){
        System.out.println("Total Ventas: " + calulcarVentas());

    }
}



package SistemaPedidosCafeteria;

public class Main {
    public static void main(String[] args) {


        //productos
        Producto cafe = new Producto("Café ", 4500);
        Producto te =  new Producto("Té ",  3000);
        Producto pastel = new Producto("Pastel ", 6000);
        Producto jugo = new Producto("Juego de piña ", 8000);

        //pedidos
        Pedido pedido1 = new Pedido(1, cafe, 2);
        Pedido pedido2 = new Pedido(2, te, 2);
        Pedido pedido3 = new Pedido(3, pastel, 3);
        Pedido pedido4 = new Pedido(4, jugo, 4);

        // cafeteria
        Cafeteria cafeteria1 = new Cafeteria("Buen Cafe ");
        Cafeteria cafeteria2 = new Cafeteria("Delicia ");

        //agregar pedido

        cafeteria1.agregarPedido(pedido1);
        cafeteria1.agregarPedido(pedido2);
        cafeteria2.agregarPedido(pedido3);
        cafeteria2.agregarPedido(pedido4);

        //entregar pedido
        pedido1.entregarPedido();
        pedido2.entregarPedido();
     //   pedido3.entregarPedido();
       // pedido4.entregarPedido();

        //mostrar detalle de pedido

        cafeteria1.mostararPedidosRegistrados();
        cafeteria2.mostararPedidosRegistrados();

        //mostrar ventas totales
        System.out.println("Ventas Totales " + cafeteria1.calulcarVentas());
        System.out.println("Ventas Totales " + cafeteria2.calulcarVentas());

        //cuantas unidades se vendieron de cada producto

        System.out.println("Unidades vendidas por producto:  ");
        cafe.mostrarInfo();
        te.mostrarInfo();
        pastel.mostrarInfo();
        jugo.mostrarInfo();


    }

}

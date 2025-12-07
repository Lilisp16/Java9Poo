package PlataFormaReservasCine;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("-- Bienvenido al Sistema de Reservas! --");



        //Crear al menos una película.

           Pelicula pelicula1 = new Pelicula("Rey Acturo", "Ficcion", 2, 3);
        Pelicula pelicula2 = new Pelicula("Rey Acturo", "Ficcion", 2, 6);


                // Crear una sala.

        Sala sala1 = new Sala("3D", 3, 1);
        Sala sala2 = new Sala("2D", 6, 2);


     //  Crear varias reservas para distintos clientes.

        Reserva reserva1 = new Reserva("Pepito", sala2, pelicula2 );
        Reserva reserva2 = new Reserva("Juan", sala1, pelicula1 );
        Reserva reserva3 = new Reserva("Arturo", sala1, pelicula1 );
        Reserva reserva4 = new Reserva("Pancracio", sala1, pelicula1 );
        Reserva reserva5 = new Reserva("Lolita", sala1, pelicula1 );


        ArrayList<Reserva> reservasTotales = new ArrayList<>();

        reservasTotales.add(reserva1);
        reservasTotales.add(reserva2);
        reservasTotales.add(reserva3);
        reservasTotales.add(reserva4);
        reservasTotales.add(reserva5);

        //Procesar las reservas.

        for( Reserva reserva: reservasTotales){
            reserva.procesarReservas();
        }

        System.out.println("\n Estado Pelicula \n");

        // La ficha actualizada de la película

        pelicula1.infoPeliculas();
        pelicula2.infoPeliculas();

        System.out.println("\n Estado Sala \n");

        //El estado actualizado de la sala

        sala1.estadoSala();
        sala2.estadoSala();

        System.out.println("\n Detalles de reserva \n");

        //Los detalles de cada reserva


        for( Reserva reserva: reservasTotales){
            reserva.detallesReservas();
        }




    }
}
package PlataFormaReservasCine;

public class Reserva {

            Pelicula tipoPelicula;
            Sala tipoSala;
            String nombreCliente;


  public Reserva(){

  }

    public Reserva(String nombreCliente, Sala tipoSala, Pelicula tipoPelicula) {
        this.nombreCliente = nombreCliente;
        this.tipoSala = tipoSala;
        this.tipoPelicula = tipoPelicula;
    }

    void procesarReservas(){

      boolean vendido = tipoPelicula.venderEntrada();
      boolean asientoOcupado = tipoSala.ocuparAsiento();

      if(vendido && asientoOcupado){
          System.out.println("Reserva exitosa a nombre de: " + nombreCliente);
      }else{
          System.out.println("No fue posible hacer la reserva");
      }

    }


   void detallesReservas(){
       System.out.println("Nombre Cliente: " + nombreCliente + " Tipo de pelicula: " +  tipoPelicula.titulo + " Sala: " + tipoSala.id +  " Tipo de Sala " +  tipoSala.tipoSala);


   }

}
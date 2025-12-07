package PlataFormaReservasCine;

public class Sala {


    //Su identificador, el tipo de sala (2D, 3D, IMAX...),
    // la capacidad total y cuántos asientos están ocupados.

    int id;
    String tipoSala;
    int capacidadTotal;       //5
    int asientosOcupados;  //3


    public Sala() {

    }

    public Sala(String tipoSala, int capacidadTotal, int id) {
        this.tipoSala = tipoSala;
        this.capacidadTotal = capacidadTotal;
        this.asientosOcupados = 0;
        this.id = id;
    }

    boolean ocuparAsiento() {

        if (asientosOcupados < capacidadTotal) {
            asientosOcupados++;
            return true;

        } else {
            System.out.println("Sala llena!");
            return false;

        }
    }


  void estadoSala() {
        System.out.println("Id: " + id + " Tipo sala: " + tipoSala + " Capacidad Total: " + capacidadTotal + " Asientos Ocupados: "  +  asientosOcupados);


    }

}


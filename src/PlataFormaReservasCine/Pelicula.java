package PlataFormaReservasCine;

public class Pelicula {



    // El título, el género, la duración y la cantidad de entradas disponibles.

    // Cuando un cliente hace una reserva, las entradas deben disminuir.

    String titulo;
    String genero;
    int duracion;
    int cantidadEntradaDisponible;


    public Pelicula() {

    }

    public Pelicula(String titulo, String genero, int duracion, int cantidadEntradaDisponible) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.cantidadEntradaDisponible = cantidadEntradaDisponible;
    }


    //metodo

    boolean venderEntrada(){

        if(cantidadEntradaDisponible > 0){
            cantidadEntradaDisponible --;
            return true;

        }else {
            System.out.println("No hay entradas disponibles");
            return false;
        }
    }


    void infoPeliculas(){
        System.out.println("Titulo: " + titulo + " Genero: " + genero + " Duracion: " + duracion + " Cantidad Disponible: " + cantidadEntradaDisponible);
    }


}

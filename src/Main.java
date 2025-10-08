//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double libro = 1.50 ;
        double videojuego = 2.5;
        double pelicula = 2.0;
        double musica = 1.0;

        int cantidadlibros = 2;
        int cantidadvideojuegos = 3;
        int cantidadpeliculas = 4 ;
        int cantidadmusica = 5 ;

        double totallibros = libro * cantidadlibros ;
        double totalmusica = musica * cantidadmusica;
        double totalvideojuego = videojuego * cantidadvideojuegos;
        double totalpelicula = pelicula * cantidadpeliculas;

        double totalingresos = totallibros + totalmusica + totalvideojuego + totalpelicula;

        System.out.println( "Ingresos totales : " +  totalingresos +  "€" );

        }
    }

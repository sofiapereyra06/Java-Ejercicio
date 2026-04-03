
package ClasesYObjetos;

public class Pelicula {
    private String titulo;
    private String genero;
    private int duracion;   
    private double precio;
    private boolean disponible;
    
    
    Pelicula(String titulo_, String genero_, int duracion_, double precio_){//parametros, es como un delivery y lo igualo porque es donde se van a guardar esos datos, osea en el atributo
        titulo=titulo_;
        genero=genero_;
        duracion=duracion_;
        precio=precio_;
        disponible=true;//porque cuando se crea una pelicula siempre esta disprnible 
    }
    
    Pelicula(String titulo_, String genero_, int duracion_){
        titulo=titulo_;
        genero=genero_;
        duracion=duracion_;
        precio=10000;
        disponible=true;
    }
    
    public void alquilar(){
        if(disponible){
            disponible=false;
            System.out.println("Película " + titulo+" alquilada correctamente :) ");
        }else{
            System.out.println("La película "+ titulo+ " no esta disponible en este momento :(");
        }
    }
    
    public void devolver(){
        disponible=true;
        System.out.println("Película "+ titulo+ " ha sido devuelta. Ya esta disponible :)");
    }
    
    public void mostrarInfo(){
        System.out.println("----------------");
        System.out.println("TÍTULO  : "+ titulo);
        System.out.println("GÉNERO  :"+ genero);
        System.out.println("DURACIÓN:"+ duracion);
        System.out.println("PRECIO  : $"+ precio);
        System.out.println("ESTADO  : "+ (disponible? "Disponible" : "Alquilada"));
        System.out.println("----------------");
    }
    
    
    public String getTitulo() { return titulo; }// porque los atributos son privados,cuando los llamamos en el main directamente ponemos este atributo 
    public String getGenero() { return genero; }
    public int getDuracion() { return duracion; }
    public double getPrecio() { return precio; }
    public boolean estaDisponible(){return disponible;}
}

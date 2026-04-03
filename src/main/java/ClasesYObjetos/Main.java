
package ClasesYObjetos;

public class Main {
    public static void main(String[] args) {
    
        VideoClub vc= new VideoClub("CineSofi");
        
        Pelicula p1= new Pelicula("Rapunzel","Animación", 100,10000);
        Pelicula p2= new Pelicula("Hush","Suspenso", 81,5500);
        Pelicula p3= new Pelicula("Avatar 3","Fantasía", 197,15000);
        
        
        Pelicula p4 = new Pelicula("Avengers","Acción",143);
        Pelicula p5 = new Pelicula("Coco","Animación",105);
        Pelicula p6 = new Pelicula("Inception","Ciencia Ficción",148);
        
        System.out.println("Cargando catálogo...");
        vc.agregarPelicula(p1);
        vc.agregarPelicula(p2);
        vc.agregarPelicula(p3);
        vc.agregarPelicula(p4);
        vc.agregarPelicula(p5);
        vc.agregarPelicula(p6);
        
        vc.mostrarCatalogo();
        
        System.out.println("-Operaciones de alquilar-");
        p1.alquilar();
        p1.alquilar();
        
        
        System.out.println("-Devolución-");
        p1.devolver();
        
        
        System.out.println("-Busquedas-");
        vc.buscarPelicula("Rapunzel");
        vc.buscarPelicula("Animación", true);
        vc.buscarPelicula(110);
        
        
    }
    
}

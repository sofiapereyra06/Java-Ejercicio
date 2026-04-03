
package ClasesYObjetos;


public class VideoClub {
    private String nombre;
    private Pelicula[] catalogo;// van a ser de tipo pelicula
    private int cantPelis;
    
    VideoClub(String nombre_, int capacidadMax){
        nombre=nombre_;
        catalogo= new Pelicula[capacidadMax];//le pasan una capacidad maxima de pelis 
        cantPelis=0;
    }
    
    VideoClub(String nombre_){
        nombre=nombre_;
        catalogo= new Pelicula[20];
        cantPelis=0;
    }
    
    public void agregarPelicula(Pelicula p){
        if(cantPelis< catalogo.length){
            catalogo[cantPelis]=p;
            cantPelis++;
            System.out.println(p.getTitulo()+" agregada al catálogo!");
        }else{
            System.out.println("Catálogo lleno. No se pudo agregar la película.");
        }
    }
    
    public void mostrarCatalogo(){
        System.out.println("----CATÁLOGO----");
        for(int i=0; i<cantPelis;i++){
            catalogo[i].mostrarInfo();
        }
    }
    
    public void buscarPelicula(String titulo){
        System.out.println("Buscando por título: "+ titulo);
        boolean encontrada=false;
        for(int i=0;i<cantPelis;i++){
            if(catalogo[i].getTitulo().equalsIgnoreCase(titulo)){
                catalogo[i].mostrarInfo();
                encontrada=true;
            }
        }
        if(!encontrada){//Si no se encontro, es decir, si encontrada es false
            System.out.println("No se encontro ninguna película con ese título:(");
        }
        
    }
    
    
    public void buscarPelicula(String genero, boolean soloDisponibles) {
        System.out.println("Buscando por género: "+ genero + "" +
                           (soloDisponibles ? " (solo disponibles)" : ""));
        boolean encontrada = false;
        for (int i = 0; i < cantPelis; i++) {
            boolean mismoGenero = catalogo[i].getGenero().equalsIgnoreCase(genero);
            boolean cumpleDisponibilidad = !soloDisponibles || catalogo[i].estaDisponible();
            if (mismoGenero && cumpleDisponibilidad) {
                catalogo[i].mostrarInfo();
                encontrada = true;
            }
        }
        if (!encontrada)
            System.out.println("No se encontraron películas con esos criterios:(");

    
}
    
    public void buscarPelicula(int duracionMax){
        System.out.println("Buscando peliculas de hasta "+ duracionMax +" minutos");
        boolean encontrada=false;
        for(int i=0;i<cantPelis;i++){
            if(catalogo[i].getDuracion()<=duracionMax){
                catalogo[i].mostrarInfo();
                encontrada=true;
            }
        }
        if(!encontrada){
            System.out.println("No se encontraron películas con esa duración:(");
        }
    }
}

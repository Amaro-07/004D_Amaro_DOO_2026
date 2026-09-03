public class Instagram {
    public static void main(String[] args) {
        crearPublicacion();
    }
    static void crearPublicacion(){
        Publicacion publicacion_pepito = new Publicacion("1", "Pepito");
        Publicacion publicacion_amaro = new Publicacion("2", "Amaro");
        Publicacion publicacion_alan = new Publicacion("3", "Alan");
        System.out.println("Los autores con sus likes son:");
        System.out.println(publicacion_pepito.getAutor() + publicacion_pepito.getLikes());
        System.out.println(publicacion_amaro.getAutor() + publicacion_amaro.getLikes());
        System.out.println(publicacion_alan.getAutor() + publicacion_alan.getLikes());
    }
}

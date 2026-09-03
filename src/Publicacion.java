public class Publicacion {
    private String id;
    private String autor;
    private String fechaCreacion;
    private int likes;
    protected boolean estaActiva;

    Publicacion(String id, String autor){
        this.id = id;
        this.autor = autor;
        this.likes = 0;
    }

    public void setAutor(String autor){
        if (autor.length() > 20) {
            System.out.println("No puede ser más de 20 caracteres.");
        } else {
            this.autor = autor;
        }
    }
    public String getAutor(){
        return this.autor;
    }

    public void darLike(){
        this.likes += 1;
    }
    public int getLikes(){
        return this.likes;
    }
}

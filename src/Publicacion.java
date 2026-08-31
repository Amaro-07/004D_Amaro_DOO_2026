public class Publicacion {
    private String id;
    private String autor;
    private String fecha_creacion;
    private int like;
    boolean nombre_validado;

    public void darLike(int like) {
        this.like = like + 1;
    }
    public int getLike(){
        return this.like;
    }
    
    public void validarAutor(String autor){
        autor = autor.toUpperCase();
        if (autor.length() < 3){
            System.out.println("El nombre del autor no debe tener 3 o más caracteres");
            nombre_validado = false;
        } else {
            this.autor = autor;
            nombre_validado = true;
        }
    }
    public String mostrarAutor(){
        return this.autor;
    }
}
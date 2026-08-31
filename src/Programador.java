public class Programador extends Personaje {
    int lenguaje_dominado;
    @Override
    public void trabajar() {
        super.trabajar();
        System.out.println("Programar funciones");
    }
}

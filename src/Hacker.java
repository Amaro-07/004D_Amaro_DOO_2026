public class Hacker extends Personaje {
    int inteligencia;
    @Override
    public void trabajar() {
        super.trabajar();
        System.out.println("Trabajando con capucha");
    }
}

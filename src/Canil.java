public class Canil {

    public static void main(String[] args) {
        System.out.println("****Bienvenidos al Canil****");

        Perro perro_profe = new Perro();
        perro_profe.nombre = "Gimil";
        perro_profe.edad = 6;
        perro_profe.peso = 40;
        perro_profe.tiene_vacuna = false;

        Perro perro_amaro = new Perro();
        perro_amaro.nombre = "Orión";
        perro_amaro.edad = 2;
        perro_amaro.peso = 3.59;
        perro_amaro.tiene_vacuna = true;

        System.out.println("Lista de perros:");
        System.out.println(perro_profe.nombre);
        System.out.println(perro_profe.edad);
        System.out.println(perro_profe.peso);
        System.out.println(perro_profe.tiene_vacuna);

        System.out.println(perro_amaro.nombre);
        System.out.println(perro_amaro.edad);
        System.out.println(perro_amaro.peso);
        System.out.println(perro_amaro.tiene_vacuna);

        if (perro_amaro.edad > 2) {
            System.out.println("La edad de tu perro es mayor que 2 años");
            System.out.println(perro_amaro.edad > 2);
        } else {
            System.out.println("La edad de tu perro es menor que 2");
            System.out.println(perro_amaro.edad > 2);
        }

        if (perro_amaro.peso <= 20) {
            System.out.println("Perro lígero");
        } else {
            System.out.println("Perro pesado");
        }

        System.out.println("Gracias por venir, hasta pronto");
    }
}

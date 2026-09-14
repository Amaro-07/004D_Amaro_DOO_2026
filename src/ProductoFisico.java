public class ProductoFisico extends Producto {
    private int costoEnvio;

    ProductoFisico(String nombre, int precioBase, int stock, int costoEnvio){
        super(nombre, precioBase, stock);
        this.costoEnvio = costoEnvio;
    }
    
    public int getCostoEnvio(){
        return this.costoEnvio;
    }

    @Override
    public int calcularPrecioFinal() {
        return getPrecioBase() + this.costoEnvio;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " y el costo de envío es $" + this.costoEnvio + ". Costo final: $" + calcularPrecioFinal();
    }
}

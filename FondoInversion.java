public class FondoInversion extends Activo{

    private String categoria;

    public FondoInversion(String simbolo, String nombre, Boolean negociable, String categoria) {
        super(simbolo, nombre, negociable);
        this.categoria = categoria;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}

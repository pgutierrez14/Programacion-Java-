public class Accion extends Activo{

    private String mercado;

    public Accion(String simbolo, String nombre, Boolean negociable, String mercado) {
        super(simbolo, nombre, negociable);
        this.mercado = mercado;
    }

    public String getMercado() {
        return mercado;
    }

    public void setMercado(String mercado) {
        this.mercado = mercado;
    }
}

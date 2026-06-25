public class Grados {
    protected double valor;
    protected String subindice = "°";
    protected String simbolo;

    /* CONSTRUCTORES */

    public Grados(double valor, String subindice, String simbolo) {
        this.valor = valor;
        this.subindice = subindice;
        this.simbolo = simbolo;
    }

    public Grados() {
    }

    /* GETTERS Y SETTERS */

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getSubindice() {
        return subindice;
    }

    public void setSubindice(String subindice) {
        this.subindice = subindice;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }

    /* METODOS */

    @Override
    public String toString() {
        return "Grados{" +
                "valor=" + valor +
                ", subindice='" + subindice + '\'' +
                ", simbolo='" + simbolo + '\'' +
                '}';
    }
}


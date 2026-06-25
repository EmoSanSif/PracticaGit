public class Farenheit extends Grados{

    /* CONSTRUCTORES */

    public Farenheit(double valor, String subindice, String simbolo) {
        super(valor, subindice, simbolo);
    }

    public Farenheit() {
        super();
    }

    /* GETTERS Y SETTERS */

    @Override
    public double getValor() {
        return super.getValor();
    }

    @Override
    public void setValor(double valor) {
        super.setValor(valor);
    }

    @Override
    public String getSubindice() {
        return super.getSubindice();
    }

    @Override
    public void setSubindice(String subindice) {
        super.setSubindice(subindice);
    }

    @Override
    public String getSimbolo() {
        return super.getSimbolo();
    }

    @Override
    public void setSimbolo(String simbolo) {
        super.setSimbolo(simbolo);
    }

    /* METODOS */

    @Override
    public String toString() {
        return "Farenheit{" +
                "valor=" + valor +
                ", subindice='" + subindice + '\'' +
                ", simbolo='" + simbolo + '\'' +
                '}';
    }

    public Farenheit parse(Celsius c) {

        double valorc = c.getValor();
        double formula = (valorc * 9/5) + 32;

        return new Farenheit(formula, subindice, "F");
    }

    public Farenheit parse(Kelvin k) {

        double valork = k.getValor();
        double formula = (valork - 273.15) * 9/5 + 32;

        return new Farenheit(formula, subindice, "F");
    }
}

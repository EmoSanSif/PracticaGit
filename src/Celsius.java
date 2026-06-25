public class Celsius extends Grados {

    /* CONSTRUCTORES */

    public Celsius(double valor, String subindice, String simbolo) {
        super(valor, subindice, simbolo);
    }

    public Celsius() {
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
        return "Celsius{" +
                "valor=" + valor +
                ", subindice='" + subindice + '\'' +
                ", simbolo='" + simbolo + '\'' +
                '}';
    }

    public Celsius parse(Farenheit f) {

        double valorf = f.getValor();
        double formula = (valorf - 32) * 5/9;

        return new Celsius(formula, subindice, "C");
    }

    public Celsius parse(Kelvin k) {

        double valork = k.getValor();
        double formula = valork - 273.15;

        return new Celsius(formula, subindice, "C");
    }
}

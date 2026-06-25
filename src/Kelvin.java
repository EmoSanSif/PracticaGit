public class Kelvin extends Grados{

    /* CONSTRUCTORES */

    public Kelvin(double valor, String subindice, String simbolo) {

        super(valor, subindice, simbolo);
    }

    public Kelvin() {
    }

    /* GETTERS Y SETTERS */



    /* METODOS */

    @Override
    public String toString() {
        return "Kelvin{" +
                "valor=" + valor +
                ", subindice='" + subindice + '\'' +
                ", simbolo='" + simbolo + '\'' +
                '}';
    }

    public Kelvin parse(Farenheit f) {

        double valorf = f.getValor();
        double formula = (valorf - 32) * 5/9 + 273.15;

        return new Kelvin(formula, subindice, "K");
    }

    public Kelvin parse(Celsius c) {

        double valorc = c.getValor();
        double formula = valorc + 273.15;

        return new Kelvin(formula, subindice, "K");
    }

}

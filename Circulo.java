public class Circulo {
    private double raio;
    public static final double PI = Math.PI;

    public Circulo(double raio) {
        if (raio < 0) throw new IllegalArgumentException("Raio não pode ser negativo.");
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        if (raio < 0) throw new IllegalArgumentException("Raio não pode ser negativo.");
        this.raio = raio;
    }

    public double area() {
        return PI * raio * raio;
    }

    public double perimetro() {
        return 2 * PI * raio;
    }
}

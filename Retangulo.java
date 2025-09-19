public class Retangulo {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        if (base < 0 || altura < 0) throw new IllegalArgumentException("Base/altura não podem ser negativas.");
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        if (base < 0) throw new IllegalArgumentException("Base não pode ser negativa.");
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura < 0) throw new IllegalArgumentException("Altura não pode ser negativa.");
        this.altura = altura;
    }

    public double area() {
        return base * altura;
    }

    public double perimetro() {
        return 2 * (base + altura);
    }
}

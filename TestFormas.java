public class TestFormas {
    public static void main(String[] args) {
        Circulo c = new Circulo(3.0);
        Retangulo r = new Retangulo(4.0, 5.0);

        System.out.printf("Círculo - raio: %.2f, área: %.4f, perímetro: %.4f%n",
                c.getRaio(), c.area(), c.perimetro());

        System.out.printf("Retângulo - base: %.2f, altura: %.2f, área: %.4f, perímetro: %.4f%n",
                r.getBase(), r.getAltura(), r.area(), r.perimetro());
    }
}

package Figuras;

public class Triangulo extends Poligono {

    public Triangulo(short base, short altura) {
        super(base, altura);
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2.0;
    }
    @Override
    public String colorFigura() {
        return "Dorado";
    }

    @Override
    public String toString() {
        return "\nTriangulo" +
                "\nBase: " + base +
                "\nAltura: " + altura +
                "\nArea: " + calcularArea() +
                "\nColor: " + colorFigura();

    }
}
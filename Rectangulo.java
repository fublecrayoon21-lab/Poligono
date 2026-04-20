package Figuras;

public class Rectangulo extends Poligono {

    public Rectangulo(short base, short altura) {
        super(base, altura);
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public String colorFigura() {
        return "Azul";
    }
    @Override
    public String toString() {
        return "\nRectangulo"+
                "\nBase: "+ base +
                "\nAltura: "+ altura+
                "\nArea: "+ calcularArea()+
                "\nColor: "+ colorFigura();

    }
}

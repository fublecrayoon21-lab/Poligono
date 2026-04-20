package Figuras;

public class Poligono {


    protected short base;
    protected short altura;

    public Poligono() {}
    public Poligono( short base, short altura) {
        this.base = base;
        this.altura = altura;
    }

    public void setBase(short base) {
        this.base = base;
    }

    public void setAltura(short altura) {
        this.altura = altura;
    }

    public String colorFigura(){
        return "Color desconocido ";
    }
    public double calcularArea(){
        return 0;
    }
    @Override
    public String toString(){
        return "Base: "+ base +
                "Altura: "+ altura+
                "Color: "+ colorFigura();

    }
}

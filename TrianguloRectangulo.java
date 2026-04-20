package Figuras;

public class TrianguloRectangulo extends Triangulo{

    public TrianguloRectangulo(short base, short altura){
        super(base, altura);
    }
    @Override
    public double calcularArea(){
        return (base*altura)/ 2.0;
    }
    @Override
    public String colorFigura(){
        return "Morado";
    }
    @Override
    public String toString(){
        return "\nTrianguloRectangulo"+
                "\nBase: "+ base+
                "\nAltura: "+altura+
                "\nArea: "+calcularArea()+
                "\nColor: "+ colorFigura();
    }
}

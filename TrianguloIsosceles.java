package Figuras;

public class TrianguloIsosceles  extends Triangulo{

    public TrianguloIsosceles(short base, short altura){
        super(base, altura);
    }
    @Override
    public double calcularArea(){
        return (base*altura)/ 2.0;
    }
    @Override
    public String colorFigura(){
        return "Amarillo";
    }
    @Override
    public String toString(){
        return "\nTrianguloIsosceles"+
                "\nBase:" + base+
                "\nAltura: "+ altura+
                "\nArea: "+ calcularArea()+
                "\nColor: "+ colorFigura();

    }

}

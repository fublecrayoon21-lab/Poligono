package Figuras;

import Figuras.Poligono;
import Figuras.Triangulo;
import Figuras.Rectangulo;
import Figuras.TrianguloIsosceles;
import Figuras.TrianguloRectangulo;


import java.util.ArrayList;
/**
 *
 * @author fuble
 */
public class GestorFiguras {
    private ArrayList<Poligono>listaFiguras;

    public GestorFiguras() {
        listaFiguras= new ArrayList<Poligono>();
    }

    public void agregarObjeto(Poligono obj){
        listaFiguras.add(obj);
    }

    public boolean arrayVacio(){
        return listaFiguras.isEmpty();
    }

    public float calcularTotal(){
        float total= 0;

        for (Poligono poligono: listaFiguras){
            total += poligono.calcularArea();}
        return total;}

    public String consultaGral(){
        String resultado= "-".repeat(30)+ "\n";
        for (Poligono poligono : listaFiguras){
            resultado += poligono.toString()+ "\n";}
        return resultado;}

    public String contarObjetos(){
        short contaTriangulo= 0;
        short contaRectangulo= 0;
        short contaTrianguloIsosceles= 0;
        short contaTrianguloRectangulo= 0;

        for (Poligono poligono: listaFiguras){
            if (poligono instanceof TrianguloIsosceles) contaTrianguloIsosceles++;
            else if (poligono instanceof TrianguloRectangulo) contaTrianguloRectangulo++;
            else if (poligono instanceof Rectangulo) contaRectangulo++;
            else if (poligono instanceof Triangulo) contaTriangulo++;
        }
        return ("\t\n Triangulo: " + contaTriangulo+ "\t\n Rectangulo:"+ contaRectangulo+
                "\t\n TrianguloIsosceles: "+ contaTrianguloIsosceles+ "\t\n TrianguloRectangulo: "+ contaTrianguloRectangulo);}


}

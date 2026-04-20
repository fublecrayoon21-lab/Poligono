package TEST;

import EntradaSalida.JOption1;
import Figuras.Poligono;
import Figuras.Triangulo;
import Figuras.Rectangulo;
import Figuras.TrianguloIsosceles;
import Figuras.TrianguloRectangulo;
import Figuras.GestorFiguras;

public class TestFiguras {
    public static void main(String[] args) {
        menuFiguras();
    }
    public static void menuFiguras(){
        String menu="Triangulo, Rectangulo, TrianguloIsosceles, TrianguloRectangulo, Consulta general, Salir";
        byte op= JOption1.botonOpciones(menu);
        GestorFiguras gestor= new GestorFiguras();

        while (op!=5){
            switch (op)
            {
                case 0:

                    gestor.agregarObjeto(new Triangulo(JOption1.leerShort("Base: "),
                            JOption1.leerShort("Altura:")));
                    break;
                case 1:
                    gestor.agregarObjeto(new Rectangulo(JOption1.leerShort("Base:"),
                            JOption1.leerShort("Altura: ")));
                    break;
                case 2:
                    gestor.agregarObjeto(new TrianguloIsosceles(JOption1.leerShort("Base:"),
                            JOption1.leerShort("Altura: ")));
                    break;
                case 3:
                    gestor.agregarObjeto(new TrianguloRectangulo(JOption1.leerShort("Base:"),
                            JOption1.leerShort("Altura: ")));
                    break;
                case 4:
                    if (gestor.arrayVacio())
                        JOption1.mostrarError("Array vacio!!");
                    else
                        JOption1.verDatos("Figuras",
                                gestor.consultaGral() +
                                        "\n" + gestor.contarObjetos() +
                                        "\nTotal de áreas: " + gestor.calcularTotal()
                        );
                    break;}
            op=JOption1.botonOpciones(menu);}
    }



}


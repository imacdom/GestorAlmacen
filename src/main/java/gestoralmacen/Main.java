package gestoralmacen;

import java.io.File;
import java.io.IOException;

public class Main {
    public static void main() throws IOException, ClassNotFoundException {
        SerializacionProductos sp= new SerializacionProductos();

        File archProductos = new File("productos.txt");
        File archSer = new File("listasProductos.ser");

        GestorAlmacen gestorAlmacen = new GestorAlmacen();
        gestorAlmacen.generarInforme(archSer,archProductos);
    }
}

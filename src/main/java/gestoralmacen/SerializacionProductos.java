package gestoralmacen;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class SerializacionProductos {

    public SerializacionProductos() throws IOException {
        ArrayList<Producto> listaProductos = crearLista();
        serializarLista(listaProductos);
    }

    private void serializarLista(ArrayList<Producto> lista) throws IOException {
        File archProductos = new File("listasProductos.ser");

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archProductos))){
            if(archProductos.canWrite()){
                oos.writeObject(lista);
            }else{
                throw new IOException("Error en la escritura de los productos");
            }

        }catch (IOException io){
            throw new IOException("Error en la serialización de los productos");
        }


    }

    private ArrayList<Producto> crearLista(){
        ArrayList<Producto> listaProductos = new ArrayList<>();

        listaProductos.add(new Producto(101,"Pantalones","ROPA",23,13.10));
        listaProductos.add(new Producto(102,"Microondas","ELECTRODOMÉSTICOS",10,44.50));
        listaProductos.add(new Producto(103,"Semilla Calabaza","AGRICULRURA",15,1.75));
        listaProductos.add(new Producto(104,"Chaleco obra","ROPA",32,9.99));
        listaProductos.add(new Producto(105,"Aspiradora","ELECTRODOMÉSTICOS",8,55));
        listaProductos.add(new Producto(106,"500ml Insecticida","AGRICULRURA",9,16.20));
        listaProductos.add(new Producto(107,"1 kg Abono","AGRICULRURA",23,20));

        return listaProductos;

    }
}

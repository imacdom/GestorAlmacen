package gestoralmacen;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class GestorAlmacen {

    public void generarInforme(File archivoEntrada, File archivoSalida) throws IOException, ClassNotFoundException {
        ArrayList<Producto> listaProductos = getProductos(archivoEntrada);

        Collections.sort(listaProductos);

        try(PrintWriter pw = new PrintWriter(new FileWriter(archivoSalida))){
            String categoria="";
            double valorTotal=0;

            pw.println("=== INFORME DE INVENTARIO ===");

            for(Producto producto : listaProductos) {

                if(categoria.isEmpty() || !categoria.equals(producto.getCategoria())){
                    categoria= producto.getCategoria();
                    pw.println("CATEGORÍA: "+ categoria);
                }
                pw.println("["+producto.getIdProducto()+"] "+ producto.getNombre()+ " Stock: "+ producto.getStock()
                            + " PVP: "+ producto.getPvp());

                valorTotal+=producto.getPvp();
            }

            pw.println("TOTAL DE PRODUCTOS: "+ listaProductos.size()+" VALOR TOTAL DE STOCK: "+ valorTotal);

        }

    }

    private ArrayList<Producto> getProductos(File archivoEntrada) throws ClassNotFoundException, IOException {
        ArrayList<Producto> listaProductos;

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivoEntrada))){
            if(!archivoEntrada.canRead()||!archivoEntrada.exists()){
                throw new IOException("EL archivo de productos no exite o no se puede leer");
            }else{
                listaProductos= ((ArrayList<Producto>) ois.readObject());
            }
        }catch (ClassNotFoundException cnfe){
            throw new ClassNotFoundException("No se pudo leer el contenedor");
        }catch (IOException io){
            throw new IOException("No ae pudo leer el archivo");
        }
        return listaProductos;
    }

}

package gestoralmacen;

import java.io.Serializable;

public class Producto  implements Serializable,Comparable<Producto> {

    private int idProducto;
    private String nombre;
    private String categoria;
    private int stock;
    private double pvp;

    public Producto(int idProducto, String nombre, String categoria, int stock, double pvp) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.stock = stock;
        this.pvp = pvp;
    }



    @Override
    public int compareTo(Producto otroProducto) {
        int resul;
        resul = this.categoria.compareTo(otroProducto.getCategoria());

        if(resul != 0){
            return resul;
        }else{
            return Integer.compare(this.idProducto, otroProducto.getIdProducto());
        }

    }

    public int getIdProducto() {
        return idProducto;
    }

    public int getStock() {
        return stock;
    }

    public double getPvp() {
        return pvp;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getNombre() {
        return nombre;
    }
}

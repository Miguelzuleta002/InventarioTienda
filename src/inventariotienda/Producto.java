/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventariotienda;

/**
 *
 * @author migue
 */
public class Producto {
    
    private static int contadorProducto=1;
   //Atributos
    private long id;
    private String nombre;
    private double precio;

    public Producto() {
      this.nombre = "";
        this.precio = 0;
        this.id=Producto.contadorProducto;
        contadorProducto++;   
    }

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.id=Producto.contadorProducto;
        contadorProducto++;
    }
    
    //setter and getter

    public long getId() {
        return id;
    }
    
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    @Override
    public String toString(){
        return "Producto" + id + "\n"+
                "nombre" + nombre + "\n"+
                precio + precio + "\n";
                
    }
   
}

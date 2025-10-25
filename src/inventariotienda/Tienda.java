/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventariotienda;

import java.util.ArrayList;

/**
 *
 * @author migue
 */
public class Tienda {
    
    //atributos
    private String nombre;
    private String direccion;
    private Inventario inventario;
    private Administrador administrador;
    
    //constructor

   

    public Tienda(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.inventario = new Inventario();
    }

    
    //setter and getter

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setAdministrador(Administrador administrador) {
        this.administrador = administrador;
    }
    
    
    //metodos para la gestion del crud
    
    public boolean agregarProducto(Producto producto){
       return this.inventario.agregarProducto(producto);
        }
    
    public Producto buscarProducto(Producto producto){
        return this.inventario.buscarProducto(producto);
    }
    
    public Producto buscarProducto(String nombre) {
        return this.inventario.buscarProducto(nombre);
    }
    
    public Producto buscarProducto(long id) {
        return this.inventario.buscarProducto(id);
    }
    
    public Producto actualizarProducto(long id, Producto producto) {
        return this.inventario.actualizarProducto(id, producto);
    }
    
    public Producto eliminarProducto(long id) {
        return this.inventario.eliminarProducto(id);
    }
    
    public String mostrarInventario(){
        return this.inventario.mostrarInventario();
    }
    
    public boolean iniciarSesion(String use, String password){
        return this.administrador.getUsarname().equals(use) && this.administrador.getPassword().equals(password);
    }
    
    public ArrayList <Producto> ObtenerProductos(){
    return this.inventario.getProductos();
    }
}

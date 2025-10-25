/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inventariotienda;

import inventariotienda.Presentacion.IniciarSesion;
import inventariotienda.Presentacion.VentanaPrincipal;



/**
 *
 * @author migue
 */
public class InventarioTienda {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Tienda tienda=new Tienda ("la bendicion","manizales la 23");
        Administrador admin=new Administrador("miguel","2002","Miguel zuleta","1001","envigado");
       VentanaPrincipal ventana=new VentanaPrincipal(tienda);
       tienda.setAdministrador(admin);
       IniciarSesion sesion=new IniciarSesion(ventana,true,tienda,ventana);
       sesion.setVisible(true);
       
      //ventana.setVisible(true);
        
        
    }
    
}

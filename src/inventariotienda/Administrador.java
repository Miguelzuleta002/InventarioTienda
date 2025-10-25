/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventariotienda;

/**
 *
 * @author migue
 */
public class Administrador extends Persona {
    
        //atributos
        private String usarname;
        private String password;
        
        //constructor

    public Administrador(String usarname, String pasword, String nombre, String cedula, String direccion) {
        super(nombre, cedula, direccion);
        this.usarname = usarname;
        this.password = pasword;
    }
        
        //getter and setter

    public String getUsarname() {
        return usarname;
    }

    public void setUsarname(String usarname) {
        this.usarname = usarname;
    }

    public String getPassword() {
        return password;
    }

    public void setPasword(String pasword) {
        this.password = pasword;
    }
    
}

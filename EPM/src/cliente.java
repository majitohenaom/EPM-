import java.util.ArrayList;

public class cliente {
    private String ID;
    private String nombre;
    private String telefono;
    private String Direccion;
    private String correo;


    public cliente(String Id,String nombre, String telefono, String Direccion, String correo){
        this.ID = Id;
        this.nombre = nombre;
        this.telefono= telefono;
        this.Direccion= Direccion;
        this.correo= correo;
    }

    public cliente() {

    }

    public void asignarID (String d){
        this.ID = d;
    }
    public String obtenerID() {
        return this.ID ;
    }

    public void asignarNombre (String nom){
        this.nombre = nom;
    }
    public String obtenerNombre() {
        return this.nombre ;
    }

    public void asignarTelefono (String tel){
        this.telefono = tel;
    }
    public String obtenerTelefono() {
        return this.telefono ;
    }

    public void asignarCorreo (String corr){
        this.correo = corr;
    }
    public String obtenerCorreo() {
        return this.correo ;
    }

    public void asignarDireccion (String dire){
        this.Direccion = dire;
    }
    public String obtenerDireccion() {
        return this.Direccion ;
    }



}




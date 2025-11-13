import java.util.ArrayList;

public class factura<Clientes> {
        private String id;
        private Clientes cliente;
        private  String direccion;
        private String descripcion;
        private double total;
        private ArrayList<servicios> listaServicios;



        public factura (String id, Clientes cliente, String direccion, String descripcion,
                        double total, ArrayList<servicios> listaServicios){

            this.id = id;
            this.cliente = cliente;
            this.direccion = direccion;
            this.descripcion = descripcion;
            this.total = total;
            this.listaServicios = listaServicios;



        }

        public factura() {

        }

    
    public ArrayList<servicios> getListaServicios() {return listaServicios;}
    public void setListaServicios(ArrayList<servicios> listaServicios) {this.listaServicios = listaServicios;}

    public void asignarid (String id){
            this.id = id;
        }
        public String obteneris() {
            return this.id ;
        }

    public Clientes getCliente() {
        return cliente;
    }

    public void setCliente(Clientes cliente) {
        this.cliente = cliente;
    }

    public void asignarDireccion (String dirc){this.direccion = dirc;}
        public String obtenerDireccion() {
            return this.direccion ;
        }

        public void asignarDescripcion (String desc){
        this.descripcion = desc;
    }
        public String obtenerDescripcion() {
        return this.descripcion;
    }

        public void asignarTotal (Double tot){this.total = tot;}
        public double obtenerTotal() { return this.total;}

    }



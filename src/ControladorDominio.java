public class ControladorDominio extends NodoServidor{
    private int usuariosActivos;

    public ControladorDominio(String hostname, int ramAsignadaGB, int usuariosActivos) {
        super(hostname, ramAsignadaGB);
        this.usuariosActivos = usuariosActivos;
    }

    public int getUsuariosActivos() {
        return usuariosActivos;
    }

    public void setUsuariosActivos(int usuariosActivos) {
        this.usuariosActivos = usuariosActivos;
    }


    @Override
    public String getDetalleRol() {
        return "Rol de controlador de dominio";
    }

    @Override
    public double calcularCarga() {
        return this.ramAsignadaGB*2 + this.usuariosActivos+0.5;
    }
}

public class ServidorVirtual extends NodoServidor{
    private String tipoSistema;

    public ServidorVirtual(String hostname, int ramAsignadaGB, String tipoSistema) {
        super(hostname, ramAsignadaGB);
        this.tipoSistema = tipoSistema;
    }

    public String getTipoSistema() {
        return tipoSistema;
    }

    public void setTipoSistema(String tipoSistema) {
        this.tipoSistema = tipoSistema;
    }


    @Override
    public String getDetalleRol() {
        return "Rol de servidor virtual";
    }

    @Override
    public double calcularCarga() {
        return ramAsignadaGB*1.5;
    }
}

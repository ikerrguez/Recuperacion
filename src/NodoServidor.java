public abstract class NodoServidor implements Monitorizable {
    protected String hostname;
    protected int ramAsignadaGB;

    public NodoServidor(String hostname, int ramAsignadaGB) {
        this.hostname = hostname;
        this.ramAsignadaGB = ramAsignadaGB;
    }

    public String getHostname() {
        return hostname;
    }

    public void setHostname(String hostname) {
        this.hostname = hostname;
    }

    public int getRamAsignadaGB() {
        return ramAsignadaGB;
    }

    public void setRamAsignadaGB(int ramAsignadaGB) {
        this.ramAsignadaGB = ramAsignadaGB;
    }

    public abstract  String getDetalleRol();
}

package cl.aiep.semana6.model;

public class Ubicacion {
    public double lat;
    public double lon;
    public long timestamp;
    public String uid;

    public Ubicacion() { }

    public Ubicacion(double lat, double lon, long timestamp, String uid) {
        this.lat = lat;
        this.lon = lon;
        this.timestamp = timestamp;
        this.uid = uid;
    }
}

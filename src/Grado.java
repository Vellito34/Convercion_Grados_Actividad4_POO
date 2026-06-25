public class Grado {
    private float Temperatura;
    private char Simbolo = '°';
    private String Nombre;

    public Grado() {
    }

    public Grado(float temperatura, char simbolo, String nombre) {
        Temperatura = temperatura;
        Simbolo = simbolo;
        Nombre = nombre;
    }

    public Grado(float temeperatura) {
        Temperatura = temeperatura;
    }


    public float getTemeperatura() {
        return Temperatura;
    }

    public void setTemeperatura(float temeperatura) {
        Temperatura = temeperatura;
    }

    public char getSimbolo() {
        return Simbolo;
    }

    public void setSimbolo(char simbolo) {
        Simbolo = simbolo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }
}

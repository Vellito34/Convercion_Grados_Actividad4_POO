public class Kelvin extends Grado{

    public Kelvin(float temeperatura) {
        super(temeperatura);
        setNombre("K");
    }

    public Kelvin() {
    }

    @Override
    public String toString() {
        return getTemeperatura() + "" + getSimbolo() + getNombre() ;
    }

    public Kelvin Parse(Fahrenheit f){
        float t = (float) ((f.getTemeperatura() - 32)*(5f/9f) + 273.15);
        return new Kelvin(t);
    }

    public Kelvin Parse(Celsius c){
        float t = (c.getTemeperatura() + 273.15f);
        return  new Kelvin(t);
    }
}

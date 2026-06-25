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

    public Fahrenheit Parse(Fahrenheit f){
        float t = ((this.getTemeperatura() - 273.15f) * (9f/5f) + 32);
        return new Fahrenheit(t);
    }

    public Celsius Parse(Celsius c){
        float t = (this.getTemeperatura() - 273.15f);
        return  new Celsius(t);
    }
}

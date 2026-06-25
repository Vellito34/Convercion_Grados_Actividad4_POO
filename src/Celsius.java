public class Celsius extends Grado{
    public Celsius(float temeperatura) {
        super(temeperatura);
        setNombre("C");
    }

    public Celsius() {
    }

    @Override
    public String toString() {
        return getTemeperatura() + "" + getSimbolo() + getNombre() ;
    }

    public Fahrenheit Parse(Fahrenheit f){
        float t = (this.getTemeperatura() *(9f/5f) + 32f);
        return new Fahrenheit(t);
    }

    public Kelvin Parse(Kelvin k){
        float t = (this.getTemeperatura() + 273.15f);
        return  new Kelvin(t);
    }
}

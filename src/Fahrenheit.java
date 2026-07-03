public class Fahrenheit extends Grado{

    public Fahrenheit(float temperatura) {
        super(temperatura);
        setNombre("F");
    }

    public Fahrenheit() {
    }

    @Override
    public String toString() {
        return getTemeperatura() + "" + getSimbolo() + getNombre() ;
    }

    public <T> Class<T> Parse(Class<T> tipo, Fahrenheit fa){
        Fahrenheit F = null;
        Class<T> r = null;
        float t;
        if (tipo == Celsius.class){
            t = (fa.getTemeperatura() - 32) * (5f / 9f);
            F = new Fahrenheit(t);
            Celsius c = new Celsius(t);
            r.cast(c);
        } else if (tipo == Kelvin.class){
            t = (float) ((fa.getTemeperatura() - 32)*(5f/9f) + 273.15);
            Kelvin k = new Kelvin(t);
            r.cast(k);
        }
        return r;
    }

    public Fahrenheit Parse(Celsius c){
        float t = (c.getTemeperatura() * (9f/5f) + 32);
        return new Fahrenheit(t);
    }

    public Fahrenheit Parse(Kelvin k){
        float t = ((k.getTemeperatura() - 273.15f) * (9f/5f) + 32);
        return new Fahrenheit(t);
    }
}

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

    //Devolver como celsius pidiendo un dato fahrenheit

    public Celsius Parse(Fahrenheit f){
        float t = (f.getTemeperatura() - 32) * (5f/9f);
        return new Celsius(t);
    }

    public Celsius Parse(Kelvin k){
        float t = (k.getTemeperatura() - 273.15f);
        return  new Celsius(t);
    }
}

package vehiculo;

public class MotoBogota {
    int cilindraje;
    String placa;
    String color;
    public MotoBogota( int cilindraje, String placa, String color)
    {
        this.cilindraje= cilindraje;
        this.placa = placa;
        this.color = color;
    }
    public String desvivir(String nombre)
    {
        return "Desvivi  a "+nombre;
    }
 public  static String atropellar(String nombre)
 {
        return  "atropelle a "+nombre;
    }
}

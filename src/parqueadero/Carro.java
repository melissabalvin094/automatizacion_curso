package parqueadero;

public class Carro
 {
    String placa;
    String marca;
    int puertas;
    public Carro(String placa, String marca, int puertas)
    {
        this.marca = marca;
        this.placa = placa;
        this.puertas = puertas;
    }
    public String informacion(){
        return "marca:" + marca + ",placa"+placa +",puertas" +puertas;
    }
}

package parqueadero;

public class Main
{
    static Carro[] parqueadero = new Carro[10];

    public static void main(String[] args)
    {
        int espacios = 10;

        // 3 carros iniciales
        Carro carroFabi  = new Carro("RMQ130", "Mazda", 4);
        System.out.println(ingresarVehiculo(carroFabi));

        Carro carroJuan  = new Carro("KXA072", "Audi", 4);
        System.out.println(ingresarVehiculo(carroJuan));

        Carro carroAlejo = new Carro("RMQ170", "hiunday", 4);
        System.out.println(ingresarVehiculo(carroAlejo));

        // Nuevos carros
        Carro vivi   = new Carro("AAA111", "Chevrolet", 4);
        System.out.println(ingresarVehiculo(vivi));

        Carro mile   = new Carro("BBB222", "Toyota", 4);
        System.out.println(ingresarVehiculo(mile));

        Carro caro   = new Carro("CCC333", "Kia", 4);
        System.out.println(ingresarVehiculo(caro));

        Carro dai    = new Carro("DDD444", "Ford", 4);
        System.out.println(ingresarVehiculo(dai));

        Carro edgar  = new Carro("EEE555", "Nissan", 4);
        System.out.println(ingresarVehiculo(edgar));

        Carro meli   = new Carro("FFF666", "BMW", 4);
        System.out.println(ingresarVehiculo(meli));

        Carro marlen = new Carro("GGG777", "Renault", 4);
        System.out.println(ingresarVehiculo(marlen));

        Carro otrico = new Carro("HHH888", "Mercedes", 4); // 11vo carro
        System.out.println(ingresarVehiculo(otrico));

        System.out.println("El parqueadero tiene " + parqueadero.length + " espacios para carros.");
    }

    // Metodo estatico booleano pra ingresar vehiculo
    public static boolean ingresarVehiculo(Carro carroMetodo)
    {
        for (int i = 0; i < parqueadero.length; i++)
        {
            if (parqueadero[i] == null)
            {
                parqueadero[i] = carroMetodo;
                System.out.println("El carro se ingresó con éxito");
                return true;
            }
        }

        System.out.println("No quedan más cupos, lo sentimos");
        return false;
    }
    //Metodo para sacar vehiculo
    public static boolean salidaVehiculo(String placa)
    {
        for (int i = 0; i < parqueadero.length; i++){


            {
            if (parqueadero[i]!=null && parqueadero[i].placa.equals(placa)) {
                parqueadero[i]=null;
                System.out.println("El carro salio de forma exitosa");
                return true;

            }
        }


    }
     System.out.println("No existe este carro");
                return false;
}
    //Metodo para mostrar parqueadero disponible
    public static void imprimirParqueadero(){
        for (int i = 0; i < parqueadero.length; i++) {
            if (parqueadero[i]!=null) {
                System.out.println("Parqueadero en la posicion: "+i+","+parqueadero[i].informacion());
            }
            else{
                System.out.println("Parqueadero en la posicion: "+i+"Vacia");
            }
            
        }
    }
}

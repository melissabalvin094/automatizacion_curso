import vehiculo.MotoBogota;

import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MotoBogota.atropellar("YJ");
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("WENAAAAAAAAAAAASSSSSSSSS!");

        System.out.println("Nueva version");

        int numero = 777;
        String nombre  = "fabian";
        char sexo='M';
        boolean vivo = true;
        MotoBogota furiaNaranja = new MotoBogota(1200,"kxa07g","Naranja" );
        System.out.println("Se creo la motora furia naranja");
        System.out.println(furiaNaranja.desvivir(nombre));
        MotoBogota.atropellar("YJ");


    }
}
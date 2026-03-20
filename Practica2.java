
import java.util.ArrayList;
import java.util.Collection;



public class Practica2 {
    public static void main(String[] args) {

        Collection<String> nombres = new ArrayList<>(); 
        nombres.add("Valeria");
        nombres.add("Mandy");
        nombres.add("Juan");

        for (String nombres1 : nombres) {
            System.err.println(nombres1);
        }

        System.out.println("\nSe encuentra Juan? " + nombres.contains("Juan"));
        nombres.remove("Juan");

        for (String nombres1 : nombres) {
            System.err.println(nombres1);
        }

     
       
    }
    
}

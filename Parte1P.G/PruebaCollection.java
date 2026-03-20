
import java.util.ArrayList;
import java.util.Collection;

public class PruebaCollection {
    public static void main(String[] args) {

        Collection<String> coll = new ArrayList<>(); 

        System.out.println("True si esta vacio: " + coll.isEmpty());
        System.out.println( "Cantiad de elementos: " + coll.size());

        coll.add("Uva");
        coll.add("Fresa");

        System.out.println("\nTrue si esta vacio: " + coll.isEmpty());
        System.out.println( "Cantiad de elementos: " + coll.size());

        Collection<String> frutas = new ArrayList<>(); 

        frutas.add("Manzana"); //Agrga un elemto
        frutas.add("Kiwi");

        frutas.addAll(coll); //Puede agregar todos los elemntos de otro arreglo y mantine los propios. 
        System.out.println( "Cantiad de elementos de frutas: " + frutas.size()); //Cuenta todas

        System.out.println( "\nCONTIENE MANZANA: " + coll.contains("Manzana")); //false
        System.out.println( "CONTIENE MANZANA: " + frutas.contains("Manzana")); // true

        System.out.println( "\nCONTIENE frutas: " + coll.containsAll(frutas)); //false
        System.out.println( "CONTIENE coll: " + frutas.containsAll(coll)); // true

        System.out.println("\nDOS Objetos son iguales: " + coll.equals(frutas)); //Si dos objetos son iguales

        frutas.remove("Kiwi"); // remueve el elemento que se indica
        coll.removeAll(coll); //Remueve todo

        System.out.println("\nSe removieron todos los elemtos coll: " + coll.size());
         System.out.println("\nSe removio un elemto frutas: " + frutas.size());





       
      
        

        


    
    }
    
}

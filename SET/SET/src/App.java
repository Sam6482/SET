import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Set<String> set = new TreeSet();
        //Set<String> set = new LinkedHashSet<>();
        //Set<String> set = new HashSet<>();
        set.add("Verde");
        set.add("Rojo");
        set.add("Azul");
        set.add("Verde");//ignora duplicados

        System.out.println(set);//print, logra imprimir los datos debido a la interfaz

        boolean existeVerde  = set.contains("Verde");//Verificar si existe x objeto dentro del set
        set.remove("Azul");//Remover por objeto {Recuerda que es por el tipo de dato}

        int tan = set.size();//Tamaño del set de datos

        for(String data : set){//Recorrido natural, puede ser tambien con fori o iterador, etc

            System.out.println("data en raw es: " + data);

        }

        System.out.println("Existe el verde?" + existeVerde);
        System.out.println("El tamaño final es de " + tan);

    }
}

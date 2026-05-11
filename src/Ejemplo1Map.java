import java.util.*;

public class Ejemplo1Map {
    public static void main (String[] args) {
        Map <String, Double> mapa = new HashMap<String, Double>();

        //Introduzco unos cuantos elementos
        System.out.println("Si introduzco un elemento nuevo: " + mapa.put("Jose", 1.70));
        mapa.put("Antonio", 1.88);
        mapa.put("Luis", 1.10);
        mapa.put("Maria", 1.90);
        mapa.put("Pedro", 1.80);
        System.out.println("Si introduzco un elemento que ya existe: " + mapa.put("Pedro", 1.70));
        System.out.println(mapa);

        //Borramos uno de ellos, tenemos que saber su clave
        mapa.remove("Pedro");
        System.out.println(mapa);

        //Vamos a obtener diferentes valores por su clave
        System.out.println(mapa.get("Maria"));
        System.out.println(mapa.get("Richard"));

        //Vamos a obtener el conjunto de claves del mapa es decir todos los nombres
        Set<String> keys = mapa.keySet();
        System.out.println(keys);

        //Vamos a obtener los valores delmapa es decir todas las estructuras
        Collection<Double> estaturas = mapa.values();
        System.out.println(estaturas);

        //Vamos a escribir las entradas o filas que tiene el map
        //iterando su conjunto de entradas. (no ocupan una posicion determinada,ya que es un conjunto)
        Set<Map.Entry<String, Double>> entrySet = mapa.entrySet();
        System.out.println(entrySet);
        for (Map.Entry<String, Double> entry : entrySet) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        //Vamos a iterar del conjunto del mapa con un iterator
        Iterator<Map.Entry<String, Double>> iterator = mapa.entrySet().iterator();
        while(iterator.hasNext()) {
            Map.Entry<String, Double> entry = iterator.next();
            if (entry.getValue() >= 1.60) {
                iterator.remove();
            }
        }
        System.out.println(mapa);
    }
}

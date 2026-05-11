import datas.Repuesto;

import java.io.*;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class TiendaRepuestosMapaEjercicio16 {
    static Map<String, Repuesto> mapa = new HashMap<String, Repuesto>();
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        cargarFichero();
        int opcion;
        do {
               //Mostrar menú
               System.out.println("**** MENÚ PARA REPUESTOS PARA EL COCHE ****");
               System.out.println("1. Dar de de alta (agregar repuesto)");
               System.out.println("2. Dar de baja (eliminar repuesto)");
               System.out.println("3. Mostrar el número de unidades en stock de cada uno");
               System.out.println("4. Guardar los datos");
               System.out.println("5. Mostrar todo");
               System.out.println("0. Salir");
               opcion = sc.nextInt();
                switch (opcion) {
                    case 1:
                        opcion1();
                        break;
                    case 2:
                        opcion2();
                        break;
                    case 3:
                        Iterator<Map.Entry<String, Repuesto>> iterator = mapa.entrySet().iterator();
                        while(iterator.hasNext()) {
                            Map.Entry<String, Repuesto> entry = iterator.next();
                            System.out.print(entry.getValue());
                        }
                        break;
                    case 4:
                        escribirDatosFichero();
                        break;
                    case 5:
                        System.out.println(mapa);
                        break;
                    default:
                        escribirDatosFichero();
                   }
        } while (opcion != 0);
    }

    //Métodos

    private static void opcion2() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca el código del repuesto");
        String codigo = sc.next();
        mapa.remove(codigo);
    }

    public static void opcion1() {
        if (mapa.isEmpty()) {
            String clv1 = "SKXLSJ782";
            String clv2 = "P9R2W4MZ1";
            String clv3 = "8B5KQX92L";
            String clv4 = "J3V1N7TR9";
            String clv5 = "Z6L0X4W2P";
            String clv6 = "M5Q9K1H3S";
            Repuesto rp1 = new Repuesto("Llantas", 16);
            Repuesto rp2 = new Repuesto("Pastillas de Freno", 12);
            Repuesto rp3 = new Repuesto("Filtro de Aceite", 25);
            Repuesto rp4 = new Repuesto("Amortiguadores", 8);
            Repuesto rp5 = new Repuesto("Correa de Distribución", 5);
            Repuesto rp6 = new Repuesto("Batería 75Ah", 10);
            mapa.put(clv1, rp1);
            mapa.put(clv2, rp2);
            mapa.put(clv3, rp3);
            mapa.put(clv4, rp4);
            mapa.put(clv5, rp5);
            mapa.put(clv6, rp6);
        }
        else {
            Scanner sc = new Scanner(System.in);
            System.out.println("Introduzca una clave para el producto");
            String codigo = sc.next();

            Scanner sc2 = new Scanner(System.in);
            System.out.println("Introduzca el nombre del producto");
            String nombre = sc2.next();
            Repuesto nuevo = new Repuesto(nombre);
            mapa.put(codigo, nuevo);
        }
        System.out.println(mapa);
    }

    public static void cargarFichero() {
        try {
            //Voy a abrir un canal de lectura de objetos sobre un fichero binario
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("repuestos.dat"));
            mapa = (Map<String, Repuesto>) ois.readObject();
            ois.close();

        } catch (FileNotFoundException e) {
            System.out.println("El fichero repuestos.dat no existe");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void escribirDatosFichero() {
        //Tengo que meter los datos de este club (this) en un fichero
        try {
            //Voy a abrir un canal de escritura de objetos sobre un fichero binario
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("repuestos.dat"));
            oos.writeObject(mapa); //Poniendo this nos referimos a este club, este objeto
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}

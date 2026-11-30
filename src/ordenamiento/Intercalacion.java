package ordenamiento;

import java.io.*; //para manejar archivos 
import java.util.Scanner; // para leer datos del teclado 

//une dos archivos ordenados en un tercer archivo ordenado 
public class Intercalacion {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        capturar(sc, "a.dat"); //primer archivo
        capturar(sc, "b.dat");// Segundo archivo
        intercalar("a.dat", "b.dat", "c.dat");  //c.dat es el resultado 
        mostrar("c.dat");
    }

    // Guarda datos en un archivo; deben capturarse en orden ascendente
    static void capturar(Scanner sc, String nombre) throws IOException {
        System.out.print("Cantidad de datos de " + nombre + ": ");
        int n = sc.nextInt();
        int anterior = Integer.MIN_VALUE; // ultimo dato aceptado 
        //El archivo se cierra solo al terminar el try
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(nombre))) {
            for (int i = 0; i < n; i++) {
                System.out.print("Dato " + (i + 1) + " (ascendente): ");
                int dato = sc.nextInt();
                // Volver a pedir si rompe el orden 
                while (dato < anterior) {
                    System.out.print("Debe ser >= " + anterior + ": ");
                    dato = sc.nextInt();
                }
                out.writeInt(dato); //Escribir en el archivo 
                anterior = dato;
            }
        }
    }

    //intercala los archivos f1 y f2 dentro de f3
    static void intercalar(String f1, String f2, String f3) throws IOException {
        try (DataInputStream a = new DataInputStream(new FileInputStream(f1));
             DataInputStream b = new DataInputStream(new FileInputStream(f2));
             DataOutputStream c = new DataOutputStream(new FileOutputStream(f3))) {
            // Cada entero ocupa 4 bytes: asi se centan los datos 
            int na = a.available() / 4, nb = b.available() / 4;
            int x = 0, y = 0;          //Dato actual de cada archivo
            boolean hayX = na > 0, hayY = nb > 0;  //Indican si quedan datos 
            if (hayX) x = a.readInt();
            if (hayY) y = b.readInt();
            while (hayX || hayY) {
            	// Sale x si Bya termino o si x es menor o igual 
                if (hayX && (!hayY || x <= y)) {   // Siguiente de A
                    c.writeInt(x);
                    hayX = --na > 0;
                    if (hayX) x = a.readInt();
                } else {                           // Siguiente de B
                    c.writeInt(y);
                    hayY = --nb > 0;
                    if (hayY) y = b.readInt();
                }
            }
        }
    }

    // Lee el archivo y muestra su contenido 
    static void mostrar(String nombre) throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream(nombre))) {
            System.out.print("Resultado:");
            for (int n = in.available() / 4; n > 0; n--) System.out.print(" " + in.readInt());
            System.out.println();
        }
    }
}
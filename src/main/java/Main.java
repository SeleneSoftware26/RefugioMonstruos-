// Práctica 10 - Refugio de monstruos incomprendidos
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class Main {

    static Scanner teclado = new Scanner(System.in);
    static ArrayList<Monstruo> monstruos = new ArrayList<>();
    static Gson gson = new GsonBuilder().setPrettyPrinting().create();
    static String fichero = "monstruos.json";

    public static void main(String[] args) {

        if (!cargarMonstruos()) {
            return;
        }

        int opcion;

        do {
            System.out.println("\nREFUGIO DE MONSTRUOS INCOMPRENDIDOS");
            System.out.println("1. Registrar nuevo monstruo");
            System.out.println("2. Mostrar todos los monstruos");
            System.out.println("3. Buscar monstruo por ID");
            System.out.println("4. Modificar monstruo");
            System.out.println("5. Adoptar monstruo");
            System.out.println("0. Salir");

            opcion = leerEntero("Selecciona una opcion: ");

            switch (opcion) {
                case 1:
                    registrarMonstruo();
                    break;

                case 2:
                    mostrarMonstruos();
                    break;

                case 3:
                    buscarMonstruo();
                    break;

                case 4:
                    modificarMonstruo();
                    break;

                case 5:
                    adoptarMonstruo();
                    break;

                case 0:
                    System.out.println("Hasta pronto.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 0);

        teclado.close();
    }

    public static int leerEntero(String mensaje) {

        System.out.print(mensaje);

        while (!teclado.hasNextInt()) {
            System.out.println("Introduce un numero entero.");
            teclado.nextLine();
            System.out.print(mensaje);
        }

        int numero = teclado.nextInt();
        teclado.nextLine();

        return numero;
    }

    public static boolean cargarMonstruos() {

        try (FileReader lector = new FileReader(fichero)) {

            Type tipo = new TypeToken<ArrayList<Monstruo>>() {}.getType();

            monstruos = gson.fromJson(lector, tipo);

            if (monstruos == null) {
                monstruos = new ArrayList<>();
            }

            return true;

        } catch (IOException | com.google.gson.JsonParseException e) {
            System.out.println("Error al cargar el fichero JSON.");
            return false;
        }
    }

    public static boolean guardarMonstruos() {

        try (FileWriter escritor = new FileWriter(fichero)) {

            gson.toJson(monstruos, escritor);
            return true;

        } catch (IOException e) {
            System.out.println("Error al guardar el fichero JSON.");
            return false;
        }
    }

    public static int generarId() {

        int id = 1;

        for (Monstruo m : monstruos) {
            if (m.getId() >= id) {
                id = m.getId() + 1;
            }
        }

        return id;
    }

    public static void registrarMonstruo() {

        int id = generarId();

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Especie: ");
        String especie = teclado.nextLine();

        int edad = leerEntero("Edad: ");

        if (edad < 0) {
            System.out.println("Edad incorrecta.");
            return;
        }

        System.out.print("Motivo de rechazo: ");
        String motivoRechazo = teclado.nextLine();

        Monstruo nuevo = new Monstruo(id, nombre, especie, edad, motivoRechazo);

        monstruos.add(nuevo);

        if (guardarMonstruos()) {
            System.out.println("Monstruo registrado correctamente.");
        }
    }

    public static void mostrarMonstruos() {

        if (monstruos.isEmpty()) {
            System.out.println("No hay monstruos en el refugio.");
        } else {
            for (Monstruo m : monstruos) {
                System.out.println(m);
            }
        }
    }

    public static Monstruo buscarPorId(int id) {

        for (Monstruo m : monstruos) {
            if (m.getId() == id) {
                return m;
            }
        }

        return null;
    }

    public static void buscarMonstruo() {

        int id = leerEntero("Introduce el ID del monstruo: ");

        Monstruo m = buscarPorId(id);

        if (m != null) {
            System.out.println(m);
        } else {
            System.out.println("Monstruo no encontrado.");
        }
    }

    public static void modificarMonstruo() {

        int id = leerEntero("Introduce el ID del monstruo: ");

        Monstruo m = buscarPorId(id);

        if (m != null) {

            System.out.print("Nuevo nombre: ");
            String nombre = teclado.nextLine();

            System.out.print("Nueva especie: ");
            String especie = teclado.nextLine();

            int edad = leerEntero("Nueva edad: ");

            if (edad < 0) {
                System.out.println("Edad incorrecta.");
                return;
            }

            System.out.print("Nuevo motivo de rechazo: ");
            String motivoRechazo = teclado.nextLine();

            m.setNombre(nombre);
            m.setEspecie(especie);
            m.setEdad(edad);
            m.setMotivoRechazo(motivoRechazo);

            if (guardarMonstruos()) {
                System.out.println("Monstruo modificado correctamente.");
            }

        } else {
            System.out.println("Monstruo no encontrado.");
        }
    }

    public static void adoptarMonstruo() {

        int id = leerEntero("Introduce el ID del monstruo adoptado: ");

        Monstruo m = buscarPorId(id);

        if (m != null) {

            monstruos.remove(m);

            if (guardarMonstruos()) {
                System.out.println("Monstruo adoptado correctamente.");
            }

        } else {
            System.out.println("Monstruo no encontrado.");
        }
    }
}

import java.util.Scanner;

public class practica {
    static Scanner scanner = new Scanner(System.in);

    static Personaje[] personajes = new Personaje[10];
    static String[] peleas = new String[10];
    static int cont_peleas = 0;
    static int cont_personajes = 0;

    static class Personaje {
        String nombre;
        String arma;
        String[] habilidades;
        int nivelPoder;

        public Personaje(String nombre, String arma, String[] habilidades, int nivelpoder) {
            this.nombre = nombre;
            this.arma = arma;
            this.habilidades = habilidades;
            this.nivelPoder = nivelpoder;
        }
    }

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n---------MENÚ DE GESTIÓN DE PERSONAJES---------");
            System.out.println("1. Agregar Personaje");
            System.out.println("2. Modificar Personaje");
            System.out.println("3. Eliminar Personaje");
            System.out.println("4. Ver Datos de un Personaje");
            System.out.println("5. Ver Listado de Personajes");
            System.out.println("6. Realizar Pelea entre Personajes");
            System.out.println("7. Ver Historial de Peleas");
            System.out.println("8. Ver Datos de Estudiante");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("\n---------Agregar Personaje---------");

                    if (cont_personajes >= personajes.length) {
                        System.out.println("Cupo lleno!");
                        break;
                    }

                    System.out.print("Ingrese nombre del personaje: ");
                    String nombre = scanner.nextLine();

                    boolean existe = false;
                    for (int i = 0; i < cont_personajes; i++) {
                        if (personajes[i].nombre.equalsIgnoreCase(nombre)) {
                            existe = true;
                            break;
                        }
                    }
                    if (existe) {
                        System.out.println("Ya existe este personaje");
                        break;
                    }

                    System.out.print("Ingrese arma del personaje: ");
                    String arma = scanner.nextLine();

                    int n_habilidades;
                    do {
                        System.out.print("Cuantas habilidades tendra: ");
                        n_habilidades = scanner.nextInt();
                        scanner.nextLine();
                    } while (n_habilidades < 1 || n_habilidades > 5);

                    String[] habilidades = new String[n_habilidades];
                    for (int h = 0; h < n_habilidades; h++) {
                        System.out.print("Ingrese habilidad " + (h + 1) + ": ");
                        habilidades[h] = scanner.nextLine();
                    }

                    int nivelPoder;
                    do {
                        System.out.print("Ingrese nivel de poder: ");
                        nivelPoder = scanner.nextInt();
                        scanner.nextLine();
                    } while (nivelPoder < 1 || nivelPoder > 100);

                    personajes[cont_personajes] = new Personaje(nombre, arma, habilidades, nivelPoder);
                    cont_personajes++;

                    System.out.println("Personaje agregado!");
                    break;

                case 2:
                    System.out.println("\n---------Modificar Personaje---------");

                    if (cont_personajes == 0) {
                        System.out.println("No hay personajes registrados.");
                        break;
                    }

                    System.out.print("Ingrese nombre del jugador a modificar: ");
                    String buscar = scanner.nextLine();

                    int indice = -1;
                    for (int i = 0; i < cont_personajes; i++) {
                        if (personajes[i].nombre.equalsIgnoreCase(buscar)) {
                            indice = i;
                            break;
                        }
                    }

                    if (indice == -1) {
                        System.out.println("No existe este personaje!");
                        break;
                    }

                    System.out.println("*Datos del Jugador*");
                    System.out.println("Nombre: " + personajes[indice].nombre);
                    System.out.println("Arma: " + personajes[indice].arma);
                    System.out.println("Nivel de poder: " + personajes[indice].nivelPoder);

                    System.out.println("Habilidades:");
                    for (int j = 0; j < personajes[indice].habilidades.length; j++) {
                        System.out.println("- " + personajes[indice].habilidades[j]);
                    }

                    System.out.print("Ingrese arma nueva: ");
                    String n_arma = scanner.nextLine();

                    int h_nuevas;
                    do {
                        System.out.print("Cuantas habilidades tendra ahora: ");
                        h_nuevas = scanner.nextInt();
                        scanner.nextLine();
                    } while (h_nuevas < 1 || h_nuevas > 5);

                    String[] habilidadnuevas = new String[h_nuevas];
                    for (int h = 0; h < h_nuevas; h++) {
                        System.out.print("Ingrese habilidad " + (h + 1) + ": ");
                        habilidadnuevas[h] = scanner.nextLine();
                    }

                    int nuevoPoder;
                    do {
                        System.out.print("Ingrese nuevo nivel de poder: ");
                        nuevoPoder = scanner.nextInt();
                        scanner.nextLine();
                    } while (nuevoPoder < 1 || nuevoPoder > 100);

                    personajes[indice].arma = n_arma;
                    personajes[indice].habilidades = habilidadnuevas;
                    personajes[indice].nivelPoder = nuevoPoder;

                    System.out.println("Personaje Editado!");
                    break;

                case 3:
                    System.out.println("\n---------Eliminar Personaje---------");

                    if (cont_personajes == 0) {
                        System.out.println("No Existen Personajes");
                        break;
                    }

                    System.out.print("Ingrese el nombre del personaje a eliminar: ");
                    String eliminar = scanner.nextLine();

                    int pos = -1;
                    for (int i = 0; i < cont_personajes; i++) {
                        if (personajes[i].nombre.equalsIgnoreCase(eliminar)) {
                            pos = i;
                            break;
                        }
                    }

                    if (pos == -1) {
                        System.out.println("No se encontro personajes con ese nombre");
                        break;
                    }

                    for (int i = pos; i < cont_personajes - 1; i++) {
                        personajes[i] = personajes[i + 1];
                    }

                    personajes[cont_personajes - 1] = null;
                    cont_personajes--;

                    System.out.println("Personaje eliminado!");
                    break;

                case 4:
                    System.out.println("\n---------Ver Datos de un Personaje---------");

                    if (cont_personajes == 0) {
                        System.out.println("No hay Personajes para mostrar");
                        break;
                    }

                    System.out.print("Ingrese el nombre para ver los Datos del Personaje: ");
                    String buscarDatos = scanner.nextLine();

                    int index_array = -1;
                    for (int i = 0; i < cont_personajes; i++) {
                        if (personajes[i].nombre.equalsIgnoreCase(buscarDatos)) {
                            index_array = i;
                            break;
                        }
                    }

                    if (index_array == -1) {
                        System.out.println("No hay datos para mostrar con este nombre!");
                        break;
                    }

                    System.out.println("ID: " + (index_array + 1));
                    System.out.println("Nombre: " + personajes[index_array].nombre);
                    System.out.println("Arma: " + personajes[index_array].arma);
                    System.out.println("Nivel de Poder: " + personajes[index_array].nivelPoder);

                    System.out.println("Habilidades:");
                    for (int h = 0; h < personajes[index_array].habilidades.length; h++) {
                        System.out.println("- " + personajes[index_array].habilidades[h]);
                    }
                    break;

                case 5:
                    System.out.println("\n---------Ver Listado de Personajes---------");

                    if (cont_personajes == 0) {
                        System.out.println("Lista Vacia");
                        break;
                    }

                    System.out.println("ID\tNombre\t\tNivel de Poder");
                    System.out.println("---------------------------------------");
                    for (int i = 0; i < cont_personajes; i++) {
                        System.out.println((i + 1) + "\t" + personajes[i].nombre + "\t\t" + personajes[i].nivelPoder);
                    }
                    break;

                case 6:
                    System.out.println("\n---------Realizar Pelea entre Personajes---------");

                    if (cont_personajes < 2) {
                        System.out.println("Al menos 2 personajes se necesitan para pelear [Registra Personajes]");
                        break;
                    }

                    System.out.print("Ingrese el nombre del primer personaje: ");
                    String p1 = scanner.nextLine();

                    System.out.print("Ingrese el nombre del segundo personaje: ");
                    String p2 = scanner.nextLine();

                    int pp1 = -1, pp2 = -1;
                    for (int i = 0; i < cont_personajes; i++) {
                        if (personajes[i].nombre.equalsIgnoreCase(p1)) {
                            pp1 = i;
                        }
                        if (personajes[i].nombre.equalsIgnoreCase(p2)) {
                            pp2 = i;
                        }
                    }

                    if (pp1 == -1 || pp2 == -1) {
                        System.out.println("Uno o Dos personajes no existen!");
                        break;
                    }

                    if (pp1 == pp2) {
                        System.out.println("Un personaje no puede pelear consigo mismo");
                        break;
                    }

                    java.time.LocalDateTime fecha = java.time.LocalDateTime.now();
                    java.time.format.DateTimeFormatter f_fecha = java.time.format.DateTimeFormatter
                            .ofPattern("dd/MM/yyyy");
                    java.time.format.DateTimeFormatter f_hora = java.time.format.DateTimeFormatter
                            .ofPattern("HH:mm:ss");

                    String registro = personajes[pp1].nombre + " vs " + personajes[pp2].nombre + " | " +
                            "Fecha -> " + fecha.format(f_fecha) +
                            " | Hora -> " + fecha.format(f_hora);

                    peleas[cont_peleas] = registro;
                    cont_peleas++;

                    System.out.println("Pelea registrada: " + registro);
                    break;

                case 7:
                    System.out.println("\n---------Ver Historial de Peleas---------");

                    if (cont_peleas == 0) {
                        System.out.println("No existen pelas en el historial [Registra Peleas]");
                        break;
                    }

                    for (int i = 0; i < cont_peleas; i++) {
                        System.out.println((i + 1) + ". " + peleas[i]);
                    }
                    break;
                case 8:
                    System.out.println("\n---------Ver Datos de Estudiante---------");
                    System.out.println("Josué Alejandro Villeda");
                    System.out.println("202300844");
                    break;
                case 9:
                    System.out.println("Saliendo del Menu...");
                    break;
                default:
                    System.out.println("Opcion no Valida!");
            }
        } while (opcion != 9);

        scanner.close();
    }
}

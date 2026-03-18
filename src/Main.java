import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UsuarioDAO dao = new UsuarioDAO();

        int opcion;

        do {
            System.out.println("\n=== MENÚ ===");
            System.out.println("1. Listar usuarios");
            System.out.println("2. Insertar usuario");
            System.out.println("3. Buscar usuario");
            System.out.println("4. Actualizar usuario");
            System.out.println("5. Eliminar usuario");
            System.out.println("0. Salir");

            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch(opcion) {

                case 1:
                    for(Usuario u : dao.listarUsuarios()) {
                        System.out.println(u);
                    }
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    dao.insertarUsuario(nombre, edad);
                    break;

                case 3:
                    System.out.print("ID: ");
                    int idBuscar = sc.nextInt();
                    System.out.println(dao.buscarPorId(idBuscar));
                    break;

                case 4:
                    System.out.print("ID: ");
                    int idAct = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();
                    System.out.print("Nueva edad: ");
                    int nuevaEdad = sc.nextInt();
                    dao.actualizarUsuario(idAct, nuevoNombre, nuevaEdad);
                    break;

                case 5:
                    System.out.print("ID: ");
                    int idDel = sc.nextInt();
                    dao.eliminarUsuario(idDel);
                    break;

            }
        } while(opcion != 0);
    }
}

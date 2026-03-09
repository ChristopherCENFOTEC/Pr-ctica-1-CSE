public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    Usuario menu = new Usuario();
    colaTicket colaActual = new colaTicket();
    ticketsResueltos finalizados = new ticketsResueltos();

    Usuario usuarioLog = null;
    int opcion;

    while (usuarioLog == null) {
        System.out.println("Bienvenido a la estación de tren" +
                "\n Inicie sesión con sus credenciales por favor: ");
        usuarioLog = menu.login();
        if (usuarioLog != null) {
            System.out.println("Bienvenido nuevamente " + usuarioLog.getNombre());
        } else {
            System.out.println("El usuario no existe, acceso denegado. ");
            return;
        }
    }
    do {
        System.out.println("Buen día, bienvenido al menú de tiquetes del tren. ");
        System.out.println("Por favor, ingrese un dígito: ");
        System.out.println("1. Ingrese al menú de administrador ");
        System.out.println("2. Ingrese al menú de usuario ");
        System.out.println("3. Salir del menú. ");

        opcion = scan.nextInt();
        scan.nextLine();

        switch (opcion) {
            case 1 -> {
                if (!usuarioLog.getRol().equalsIgnoreCase("Administrador")) {
                    System.out.println("Solo administradores pueden acceder a este menú. ");
                } else {
                    int opcionAdmin = 0;
                    do {
                        System.out.println("Buen día, bienvenido al menú de administradores. ");
                        System.out.println("Por favor, ingrese un dígito: ");
                        System.out.println("1. Ver siguiente tiquete en cola. ");
                        System.out.println("2. Resolver el siguiente tiquete en cola. ");
                        System.out.println("3. Ver tiquetes resueltos. ");
                        System.out.println("4. Salir del menú de administrador. ");
                        opcionAdmin = scan.nextInt();
                        scan.nextLine();
                        switch (opcionAdmin) {
                            case 1 -> {
                                ticket siguiente = colaActual.verFrente();
                                if (siguiente != null) {
                                    System.out.println("El siguiente tiquete en cola es: " + siguiente);
                                }
                            }
                            case 2 -> {
                                ticket pendiente = colaActual.remover();
                                if (pendiente != null) {
                                    finalizados.insertarNodoInicio(pendiente);
                                    System.out.println("El siguiente tiquete se ha resuelto " + pendiente);
                                }
                            }
                            case 3 -> {
                                finalizados.mostrarLista();
                            }
                            case 4 -> {
                                System.out.println("Ha salido del menú de administrador.");
                            }
                        }
                    } while (opcionAdmin != 4);
                }
            }
            case 2 -> {
                int opcionUsuario = 0;
                do {
                    System.out.println("Buen día, bienvenido al menú de usuarios. ");
                    System.out.println("Por favor, ingrese un dígito: ");
                    System.out.println("1. Agregar tiquete a la cola. ");
                    System.out.println("2. Observar tiquetes resueltos. ");
                    System.out.println("3. Salir del menú de usuario. ");
                    opcionUsuario = scan.nextInt();
                    scan.nextLine();
                    switch (opcionUsuario) {
                        case 1 -> {
                            System.out.println("Registre el nombre asociado a su ticket por favor. ");
                            String nombre = scan.nextLine();
                            System.out.println("Registre la descripción asociada a su ticket por favor. ");
                            String descripcion = scan.nextLine();
                            System.out.println("Registre la cantidad deseada de tickets por favor. ");
                            int cantidad = scan.nextInt();
                            scan.nextLine();
                            System.out.println("Registre la prioridad de sus tickets por favor. ");
                            byte prioridad = scan.nextByte();
                            scan.nextLine();
                            LocalDate fechaCrea = LocalDate.now();
                            colaActual.insertar(nombre, 0, descripcion, fechaCrea, cantidad, null, prioridad);
                            System.out.println("Su tiquete se ha agregado a la cola con exito. ");
                        }
                        case 2 -> {
                            finalizados.mostrarLista();
                        }
                        case 3 -> {
                            System.out.println("Ha salido del menú de usuario.");
                        }
                    }
                } while (opcionUsuario != 3);
            }
            case 3 -> {
                System.out.println("Ha salido del sistema.");
                break;
                    }
            default -> System.out.println("Por favor elija una opción de las anteriormente mostradas.");
        }
    }while (opcion != 3);
}
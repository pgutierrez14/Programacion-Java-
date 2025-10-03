import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)throws IOException  {
        int opcion, seleccion;
        String nombre1 = null, entidad1 =null, iban1 =null;
        double saldo1 =0, cantidad;
        Scanner teclado = new Scanner(System.in);
        Cuenta nueva1 = new Cuenta(entidad1,iban1,saldo1);
        Cartera cartera1 = new Cartera(nombre1, nueva1);

        do {
            opcion = menu();

            switch (opcion) {
                case 1:
                    String nombreC, entidad, iban;
                    double saldo;
                    System.out.println("¿En que entidad bancaria deseas crear tu cuenta?");
                    entidad = teclado.next();
                    System.out.println("Introduce el nombre del titular: ");
                    nombreC = teclado.next();
                    System.out.println("Introduce el IBAN de tu cuenta: ");
                    iban = teclado.next();
                    System.out.println("Introduce el saldo inicial de tu cuenta: ");
                    saldo = teclado.nextDouble();

                    Cuenta nuevaC = new Cuenta(entidad, iban, saldo);
                    Cartera cartera = new Cartera(nombreC, nuevaC);

                    nueva1 = nuevaC;
                    cartera1 = cartera;

                    break;
                case 2:
                    System.out.println("¿Que cantidad desea ingresar en la cuenta?");
                    cantidad = teclado.nextDouble();
                    nueva1.ingresarEnCuenta(cantidad);
                    nueva1.toString();

                    break;
                case 3:
                    System.out.println("¿Que cantidad deseas retirar de tu cuenta ?");
                    cantidad = teclado.nextDouble();
                    nueva1.retirarDeCuenta(cantidad);
                    break;
                case 4:
                    String datos;
                    datos = nueva1.toString();
                    System.out.println(datos);
                    break;
                case 5:
                    int numero;
                    LocalDate fecha = LocalDate.now();
                    String simbolo1, nombre, merCat;
                    double precio, comision;
                    Activo activo = null;
                    System.out.println("Introduce el simbolo de tu activo: ");
                    simbolo1 = teclado.next();
                    if (cartera1.BuscaActivo(simbolo1)) {
                        System.out.println("Su activo se ha encontrado");
                        activo = cartera1.sacaActivo(simbolo1);
                    } else {
                        System.out.println("Introduce el nombre de tu nuevo activo: ");
                        nombre = teclado.next();

                        System.out.println("Selecciona el tipo de activo que vs a crear: \n 1- Accion \n 2- ETF \n 3- Fondo de inversion");
                        seleccion = teclado.nextInt();
                        switch (seleccion) {
                            case 1:
                                System.out.println("¿En que mercado está tu activo?");
                                merCat = teclado.next();
                                activo = new Accion(simbolo1, nombre, true, merCat);
                                break;
                            case 2:
                                System.out.println("¿Cual es la categoria de tu ETF?");
                                merCat = teclado.next();
                                activo = new Accion(simbolo1, nombre, true, merCat);
                                break;
                            case 3:
                                System.out.println("¿Cual es la categoria de tu fondo de inverison?");
                                merCat = teclado.next();
                                activo = new FondoInversion(simbolo1, nombre, true, merCat);
                                break;
                        }
                    }
                    System.out.println("Introduce el numero de activos que deseas comprar: ");
                    numero = teclado.nextInt();
                    System.out.println("¿A que precio vas a comprar?");
                    precio = teclado.nextDouble();
                    System.out.println("¿Que comision vas a pagar?");
                    comision = teclado.nextDouble();
                    cartera1.comprar(activo, fecha, numero, precio, comision);
                    break;
                case 6:
                    LocalDate fecha2 = LocalDate.now();
                    int numero2, comision2;
                    double precio2;
                    String simbolo2;
                    Activo activo2;
                    System.out.println("Introduce el simbolo de tu activo: ");
                    simbolo2 = teclado.next();
                    activo2 = cartera1.sacaActivo(simbolo2);
                    System.out.println("¿Cual es el numero de acciones que desea vender?");
                    numero2 = teclado.nextInt();
                    System.out.println("¿A que precio quieres vender tus acciones?");
                    precio2 = teclado.nextDouble();
                    System.out.println("¿Que comision vas a pagar?");
                    comision2 = teclado.nextInt();

                    if (activo2 != null) {
                        cartera1.vender(activo2, fecha2, numero2, precio2, comision2);
                    } else {
                        System.out.println("No posee ese activo");
                    }
                    break;
                case 7:
                    String simbolo3;
                    double valor, comision3;
                    LocalDate fecha3 = LocalDate.now();
                    Activo activo3;
                    System.out.println("¿Cual es el simbolo de su activo?");
                    simbolo3 = teclado.next();
                    activo3 = cartera1.sacaActivo(simbolo3);

                    System.out.println("¿Cual es el valor de los dividendos?");
                    valor = teclado.nextDouble();
                    System.out.println("¿Que comisión va a pagar?");
                    comision3 = teclado.nextInt();
                    cartera1.cobrarDividendos(activo3, fecha3, valor, comision3);
                    break;
                case 8:
                   cartera1.escribirOperaciones();
                    break;
                case 9:
                    LocalDate fechaInicial, fechaFinal;
                    System.out.println("Introduzca la fecha inicial del informe: ");
                    fechaInicial = LocalDate.parse(teclado.next());

                    System.out.println("Introduzca la fecha final del informe: ");
                    fechaFinal = LocalDate.parse(teclado.next());

                    cartera1.operacionesEntreFechas(fechaInicial,fechaFinal);

                    break;
                case 10:
                    LocalDate fecha4 = LocalDate.now();
                    double rentabilidad;
                    System.out.println("La fecha de hoy es : " + fecha4);
                    rentabilidad = cartera1.rentabilidad(fecha4);
                    System.out.println("La rentabilidad de tus operaciones a dia de hoy es de: " + rentabilidad + "%");
                    break;
                case 11:
                    LocalDate fecha5;
                    System.out.println("Introduce la fecha en la cual quieres saber la rentabilidad de tus operaciones: ");
                    fecha5 = LocalDate.parse(teclado.next());
                    rentabilidad = cartera1.rentabilidad(fecha5);
                    System.out.println("La rentabilidad de tus operaciones a dia de hoy es de: " + rentabilidad + "%");
                    break;
            }
        } while (opcion != 12);
    }


    private static int menu() {
        int seleccion;
        System.out.println("""
                1- Crear una Cartera.
                2- Ingresar dinero en cuenta.\s
                3- Retirar dinero de la cuenta.
                4- Obtener informacion de la cuenta y su saldo.
                5- Realizar la compra de un activo.
                6- Realizar una venta.
                7- Cobrar dividendos.
                8- Informe de las operaciones realizadas.
                9- Informe de operaciones entre fechas.
                10- Calcular rentabilidad.
                11- Calcular rentabilidad hasta una fecha.
                12- Finalizar.\s""");

        seleccion = pedirNumero(0,12);
        return seleccion;

    }

    private static int pedirNumero(int a, int b) {
        Scanner teclado = new Scanner(System.in);
        int seleccion;

        do {
            try {
                System.out.print("Introduzca un número entre " + a + " y " + b + ": ");
                seleccion = teclado.nextInt();
            } catch (Exception e) {
                System.out.println("Debe introducir un número");
                teclado.nextLine();
                seleccion = a - 1;
            }
        } while (seleccion < a || seleccion > b);

        return seleccion;
    }
}
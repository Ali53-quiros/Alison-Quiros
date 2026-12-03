/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package caso.programado.pkg2;

import javax.swing.JOptionPane;

/**
 *
 * @author Laboratorio
 */
public class CasoProgramado2 {

    /**
     * @param args the command line arguments
     */
    
    // Habitaciones
    static Habitacion[][] habitaciones = new Habitacion[5][5];
    // Variables
    static double variableHabitacionesTodos = 0;
    static int variableNumeroHabitacion = 0;
    static int variableUno = 20;

    public static void main(String[] args) {
        precargarHabitaciones();
        int menu;
        do { 
            menu = Integer.parseInt(JOptionPane.showInputDialog("HOTEL HILTON\n"
                    + "=====================\n"
                    + "1. Ver habitaciones\n"
                    + "2. Modificar habitación\n"
                    + "3. Resumen del hotel\n"
                    + "4. Salir\n"
                    + "=====================\n\n"
                    + "Digite una opción:"));

            switch (menu) {
                case 1:
                    visualizarHabitaciones();
                    break;
                case 2:
                    modificarHabitacion();
                    break;
                case 3:
                    resumenHotel();
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null,"Gracias por utilizar el sistema del hotel.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Opción incorrecta.");
            }
        } while (menu != 4);
    }
    // Precarga de las 25 habitaciones
    public static void precargarHabitaciones() {
        String[][] tipos = {
            {"Simple", "Doble", "Simple", "Doble", "Simple"},
            {"Simple", "Doble", "Simple", "Simple", "Simple"},
            {"Simple", "Simple", "Simple", "Doble", "Simple"},
            {"Simple", "Simple", "Simple", "Simple", "Simple"},
            {"Simple", "Simple", "Simple", "Simple", "Simple"}
        };
        double[][] precios = {
            {50, 60, 40, 40, 40},
            {50, 60, 40, 40, 40},
            {50, 60, 40, 30, 40},
            {40, 40, 40, 40, 40},
            {30, 30, 30, 30, 40}
        };
        String[][] estados = {
            {"Libre", "Libre", "Libre", "Libre", "Libre"},
            {"Ocupada", "Libre", "Libre", "Libre", "Libre"},
            {"Sucia", "Libre", "Libre", "Libre", "Sucia"},
            {"Libre", "Libre", "Libre", "Libre", "Sucia"},
            {"Libre", "Libre", "Libre", "Libre", "Libre"}
        };
        variableHabitacionesTodos = 0;
        variableNumeroHabitacion = 0;
        variableUno = 20;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                int numero = (5 - i) * 100 + (j + 1);
                habitaciones[i][j] = new Habitacion(numero,
                        tipos[i][j],
                        precios[i][j],
                        estados[i][j]);
                variableHabitacionesTodos =
                        variableHabitacionesTodos
                        + habitaciones[i][j].getPrecio();

                variableNumeroHabitacion =
                        variableNumeroHabitacion
                        + habitaciones[i][j].getNumero();
            }
        }
    }
    // Ver todas las habitaciones
    public static void visualizarHabitaciones() {
          for (int i = 0; i < 5; i++) {
        String resultado = "*** HOTEL HILTON ***\n\n";
        resultado = resultado + "PISO " + (5 - i) + "\n";

        for (int j = 0; j < 5; j++) {
            resultado = resultado
                    + "Habitación: " + habitaciones[i][j].getNumero()
                    + "\nTipo: " + habitaciones[i][j].getTipo()
                    + "\nPrecio: ₡" + habitaciones[i][j].getPrecio()
                    + "\nEstado actual: " + habitaciones[i][j].getEstadoA()
                    + "\n--------------------\n";
        }
        JOptionPane.showMessageDialog(null, resultado);
    }
}
    // Cambiar la información de una habitación
    public static void modificarHabitacion() {
        String lectura;
        int numero;
        boolean encontrado = false;
        lectura = JOptionPane.showInputDialog("Ingrese el número de habitación que quiere modificar:"+
                "\nPiso 5- 501,502,503,504,505"+ 
                "\nPiso 4- 401,402,403,404,405"+
                "\nPiso 3- 301,302,303,304,305"+
                "\nPiso 2- 201,202,203,204,205"+
                "\nPiso 1- 101,102,103,104,105");
        numero = Integer.parseInt(lectura);
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (habitaciones[i][j].getNumero() == numero) {
                    encontrado = true;
                    int opcion = Integer.parseInt(JOptionPane.showInputDialog("Habitación: " + numero
                                    + "\n\n1. Modificar estado"
                                    + "\n2. Modificar tipo"
                                    + "\n3. Modificar precio"
                                    + "\n\nDigite una opción:"));
                    switch (opcion) {
                        case 1:
                            String estado = JOptionPane.showInputDialog(
                                    "Ingrese el nuevo estado:\n" + "Libre\nOcupada\nSucia");
                            habitaciones[i][j].setEstadoA(estado);
                            JOptionPane.showMessageDialog(null,"Estado modificado correctamente.");
                            break;
                        case 2:
                            String tipo = JOptionPane.showInputDialog("Ingrese el nuevo tipo:\n" + "Simple\nDoble");
                            habitaciones[i][j].setTipo(tipo);
                            JOptionPane.showMessageDialog(null,"Tipo modificado correctamente.");
                            break;
                        case 3:
                            double precio = Double.parseDouble(
                                    JOptionPane.showInputDialog("Ingrese el nuevo precio:"));
                            habitaciones[i][j].setPrecio(precio);
                            JOptionPane.showMessageDialog(null,"Precio modificado correctamente.");
                            break;
                        default:
                            JOptionPane.showMessageDialog(null,"Opción incorrecta.");
                    }
                }
            }
        }

        if (encontrado == false) {
            JOptionPane.showMessageDialog(null,"La habitación que ingreso no existe.");
        }
    }
    // Estado del hotel
    public static void resumenHotel() {
        int libres = 0;
        int ocupadas = 0;
        int sucias = 0;
        double gananciaTotal = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (habitaciones[i][j].getEstadoA().equalsIgnoreCase("Libre")) {
                    libres++;
                } else if (habitaciones[i][j].getEstadoA().equalsIgnoreCase("Ocupada")) {
                    ocupadas++;
                    gananciaTotal = gananciaTotal + habitaciones[i][j].getPrecio();
                } else if (habitaciones[i][j].getEstadoA().equalsIgnoreCase("Sucia")) {
                    sucias++;
                }
            }
        }
        int totalHabitaciones = libres + ocupadas + sucias;
        double porcentajeLibres = (libres * 100.0) / totalHabitaciones;
        double porcentajeOcupadas = (ocupadas * 100.0) / totalHabitaciones;
        double porcentajeSucias = (sucias * 100.0) / totalHabitaciones;

        String resultado = "*** RESUMEN DEL HOTEL ***\n\n";

        resultado = resultado
                + "Total de habitaciones: " + totalHabitaciones
                + "\n\nHabitaciones libres: " + libres
                + "\nPorcentaje de habitaciones libres: " + porcentajeLibres + "%"
                +"\n----------------------------------\n"
                + "\nHabitaciones ocupadas: " + ocupadas
                + "\nPorcentaje de habitaciones ocupadas: " + porcentajeOcupadas + "%"
                +"\n----------------------------------\n"
                + "\nHabitaciones sucias: " + sucias
                + "\nPorcentaje de habitaciones sucias: " + porcentajeSucias + "%"
                +"\n----------------------------------\n"
                + "\nGanancia actual del hotel:  ₡" + gananciaTotal
                +"\n----------------------------------\n"
                + "\nSuma de precios de todas las habitaciones:  ₡"
                + variableHabitacionesTodos
                +"\n----------------------------------\n"
                + "\nSuma de números de habitaciones: "
                + variableNumeroHabitacion
                +"\n----------------------------------\n"
                + "\nValor de variableUno: " + variableUno;

        JOptionPane.showMessageDialog(null, resultado);
    }
}

    
    


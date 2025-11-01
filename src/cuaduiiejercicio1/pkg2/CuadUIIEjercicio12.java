/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cuaduiiejercicio1.pkg2;

/**
 *
 * @author hugoa
 */
public class CuadUIIEjercicio12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int salarioNeto;
        int pagoXHoras = 20, horasTrabajadas = 35;

        salarioNeto = (horasTrabajadas >= 40)
                ? (pagoXHoras * horasTrabajadas) + 500
                : (pagoXHoras * horasTrabajadas);

        System.out.println("El salario del empleado es " + salarioNeto);

    }

}

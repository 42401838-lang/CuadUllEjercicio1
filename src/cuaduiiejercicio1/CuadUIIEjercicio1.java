/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cuaduiiejercicio1;

/**
 *
 * @author HP
 */
public class CuadUIIEjercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int pagoXHoras = 20, horasTrabajadas = 35;
        int salarioNeto = (horasTrabajadas >= 40)
                ? (pagoXHoras * horasTrabajadas) + 500
                : pagoXHoras * horasTrabajadas;

        System.out.println("El salario del empleado es " + salarioNeto);

    }
}

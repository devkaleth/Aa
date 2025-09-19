//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Ejercicio2 ej2 = new Ejercicio2();
        ej2.mostrarSaludo();
        ej2.mostrarDoble(5);
        int cuadrado = ej2.calcularCuadrado(4);
        System.out.println("El cuadrado de 4 es: " + cuadrado);
    }
}
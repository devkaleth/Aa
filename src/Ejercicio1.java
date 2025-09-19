public class Ejercicio1 {

    public Ejercicio1 (){}

    public void Saludar () {
        System.out.print("Hola bienvenido\n");
    }

    public void Sumar (int n1, int n2) {
        int total = n1 + n2;
        System.out.print(String.format("la suma de los numeros es : %d \n" , total));
    }

    public double calcularPromedio(double nota1, double nota2, double nota3) {
        return (nota1 + nota2 + nota3) / 3;
    }
}

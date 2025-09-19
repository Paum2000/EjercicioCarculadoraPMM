import javax.swing.plaf.basic.BasicInternalFrameTitlePane;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bienbebido a la canculadora");
        System.out.println("Ingrese el primer numero");
        String num1 = sc.nextLine();
        System.out.println("Ingrese el segundo numero");
        String num2 = sc.nextLine();
        System.out.println("Ingrese el operando");
        char op = sc.next().charAt(0);
        double resultado=0;
        if (comprobarInt(num1, num2)){
            double nu1 = Double.parseDouble(num1);
            double nu2 = Double.parseDouble(num2);
            resultado = realizarOperacion(nu1,nu2,op);
            if (resultado!=Double.MIN_VALUE) {
                System.out.println("El resultado es: " + resultado);
            }else {
                System.out.println("Error: operacion no valoda por el operador");
            }
        }else{
            System.out.println("Error: operacion no valida, numeros no validos");
        }
    }
    static double realizarOperacion(double num1, double num2, char operacion) {
        switch (operacion) {
            case '+':
                return num1 + num2;
            case '-':
                return num1 - num2;
            case '*':
                return num1 * num2;
            case '/':
                return num2 != 0 ? num1 / num2 : num1;
            default:
                return Double.MIN_VALUE;
        }
    }
    static boolean  comprobarInt(String num1, String num2) {
        try{
            Double.parseDouble(num1);
            Double.parseDouble(num2);
            return true;
        }catch (Exception e) {
            return false;
        }

    }
}
package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Client {

    public static void main(String[] args) {

        try {
            Registry registry =
                    LocateRegistry.getRegistry("localhost", 1099);

            Calculator calculator =
                    (Calculator) registry.lookup("CalculatorService");

            int a = 20;
            int b = 10;

            System.out.println("First Number  : " + a);
            System.out.println("Second Number : " + b);

            System.out.println("Addition       : "
                    + calculator.add(a, b));

            System.out.println("Subtraction    : "
                    + calculator.subtract(a, b));

            System.out.println("Multiplication : "
                    + calculator.multiply(a, b));

            System.out.println("Division       : "
                    + calculator.divide(a, b));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
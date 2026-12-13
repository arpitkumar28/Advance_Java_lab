package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {

    public static void main(String[] args) {

        try {
            CalculatorImpl calculator = new CalculatorImpl();

            Registry registry = LocateRegistry.createRegistry(1099);

            registry.rebind("CalculatorService", calculator);

            System.out.println("RMI Server Started...");
            System.out.println("Calculator Service is Ready...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
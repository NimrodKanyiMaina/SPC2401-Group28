
package server;

import common.GradeService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class GradeServer {

    public static void main(String[] args) {

        try {
            int port = 1099;

            // Create the RMI registry
            Registry registry = LocateRegistry.createRegistry(port);

            // Create the marks store
            MarksStore marksStore = new MarksStore();

            // Create the remote service
            GradeService service = new GradeServiceImpl(marksStore);

            // Register the service
            registry.rebind("GradeService", service);

            System.out.println("--------------------------------");
            System.out.println("KYUCampusGrade RMI Server Started");
            System.out.println("Registry port: " + port);
            System.out.println("Service: GradeService");
            System.out.println("--------------------------------");

        } catch (Exception e) {
            System.err.println("Server startup failed:");
            e.printStackTrace();
        }
    }
}

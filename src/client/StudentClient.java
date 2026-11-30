
package client;

import common.GradeService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class StudentClient {

    public static void main(String[] args) {

        String host = args.length > 0 ? args[0] : "localhost";
        int port = args.length > 1
                ? Integer.parseInt(args[1]) : 1099;

        try (Scanner scanner = new Scanner(System.in)) {

            Registry registry =
                    LocateRegistry.getRegistry(host, port);

            GradeService service =
                    (GradeService) registry.lookup("GradeService");

            StudentNotification notification =
                    new StudentNotification();

            System.out.println("================================");
            System.out.println("KYUCampusGrade - Student Portal");
            System.out.println("================================");

            System.out.print("Enter your Student ID: ");
            String studentId = scanner.nextLine();

            while (true) {

                System.out.println("\n1. View my mark");
                System.out.println("2. Subscribe to unit notifications");
                System.out.println("3. Unsubscribe from unit notifications");
                System.out.println("4. Exit");

                System.out.print("Choose an option: ");
                String choice = scanner.nextLine();

                try {

                    switch (choice) {

                        case "1":
                            System.out.print("Enter unit code: ");
                            String viewUnit = scanner.nextLine();

                            double mark = service.getMark(
                                    studentId, viewUnit);

                            System.out.println(
                                    "Your mark for " + viewUnit
                                            + " is: " + mark);
                            break;

                        case "2":
                            System.out.print("Enter unit code: ");
                            String subscribeUnit =
                                    scanner.nextLine();

                            System.out.print(
                                    "Lease duration in minutes: ");

                            long minutes = Long.parseLong(
                                    scanner.nextLine());

                            service.subscribe(
                                    studentId,
                                    subscribeUnit,
                                    notification,
                                    minutes * 60 * 1000
                            );

                            System.out.println(
                                    "Successfully subscribed to "
                                            + subscribeUnit);
                            break;

                        case "3":
                            System.out.print("Enter unit code: ");
                            String unsubscribeUnit =
                                    scanner.nextLine();

                            service.unsubscribe(
                                    studentId,
                                    unsubscribeUnit
                            );

                            System.out.println(
                                    "Successfully unsubscribed.");
                            break;

                        case "4":
                            System.out.println(
                                    "Student portal closed.");
                            return;

                        default:
                            System.out.println(
                                    "Invalid option. Try again.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Please enter a valid number.");

                } catch (Exception e) {
                    System.out.println(
                            "Operation failed: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            System.err.println("Could not connect to the server.");
            e.printStackTrace();
        }
    }
}

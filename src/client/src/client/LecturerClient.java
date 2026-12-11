
package client;

import common.GradeService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;
import java.util.UUID;

public class LecturerClient {

    public static void main(String[] args) {

        String host = args.length > 0 ? args[0] : "localhost";
        int port = args.length > 1
                ? Integer.parseInt(args[1]) : 1099;

        try (Scanner scanner = new Scanner(System.in)) {

            Registry registry =
                    LocateRegistry.getRegistry(host, port);

            GradeService service =
                    (GradeService) registry.lookup("GradeService");

            System.out.println("================================");
            System.out.println("KYUCampusGrade - Lecturer Portal");
            System.out.println("Connected to: " + host);
            System.out.println("================================");

            while (true) {

                System.out.println("\n1. Submit student mark");
                System.out.println("2. Publish unit marks");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine();

                try {

                    switch (choice) {

                        case "1":
                            System.out.print("Student ID: ");
                            String studentId = scanner.nextLine();

                            System.out.print("Unit code: ");
                            String unitCode = scanner.nextLine();

                            System.out.print("Enter mark: ");
                            double mark = Double.parseDouble(
                                    scanner.nextLine());

                            String requestId =
                                    UUID.randomUUID().toString();

                            service.submitMark(
                                    studentId,
                                    unitCode,
                                    mark,
                                    requestId
                            );

                            System.out.println(
                                    "Mark submitted successfully.");
                            break;

                        case "2":
                            System.out.print("Unit code: ");
                            String publishUnit =
                                    scanner.nextLine();

                            service.publishMarks(publishUnit);

                            System.out.println(
                                    "Marks published successfully.");
                            break;

                        case "3":
                            System.out.println(
                                    "Lecturer portal closed.");
                            return;

                        default:
                            System.out.println(
                                    "Invalid option. Try again.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Please enter a valid numerical mark.");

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

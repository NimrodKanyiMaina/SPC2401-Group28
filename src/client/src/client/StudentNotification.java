
package client;

import common.GradeListener;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class StudentNotification extends UnicastRemoteObject
        implements GradeListener {

    public StudentNotification() throws RemoteException {
        super();
    }

    @Override
    public void onMarksPublished(String unitCode, String message)
            throws RemoteException {

        System.out.println("\n================================");
        System.out.println("NEW MARKS NOTIFICATION");
        System.out.println("Unit: " + unitCode);
        System.out.println(message);
        System.out.println("================================\n");
    }
}

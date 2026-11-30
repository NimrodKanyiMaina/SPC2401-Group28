
package common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface GradeListener extends Remote {

    void onMarksPublished(String unitCode, String message)
            throws RemoteException;
}

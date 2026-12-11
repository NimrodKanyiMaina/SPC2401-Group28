
package common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface GradeService extends Remote {

    void submitMark(
            String studentId,
            String unitCode,
            double mark,
            String requestId
    ) throws RemoteException, InvalidMarkException, StudentNotFoundException;

    double getMark(
            String studentId,
            String unitCode
    ) throws RemoteException, StudentNotFoundException;

    void publishMarks(
            String unitCode
    ) throws RemoteException;

    void subscribe(
            String studentId,
            String unitCode,
            GradeListener listener,
            long leaseDurationMillis
    ) throws RemoteException, StudentNotFoundException;

    void unsubscribe(
            String studentId,
            String unitCode
    ) throws RemoteException;
}

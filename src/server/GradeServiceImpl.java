
package server;

import common.*;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class GradeServiceImpl extends UnicastRemoteObject
        implements GradeService {

    private final MarksStore marksStore;

    private final Map<String, GradeListener> listeners =
            new ConcurrentHashMap<>();

    private final Map<String, Long> leases =
            new ConcurrentHashMap<>();

    private final Set<String> processedRequests =
            ConcurrentHashMap.newKeySet();

    private final ExecutorService notificationPool =
            Executors.newFixedThreadPool(4);

    public GradeServiceImpl(MarksStore marksStore)
            throws RemoteException {
        super();
        this.marksStore = marksStore;
    }

    @Override
    public void submitMark(String studentId, String unitCode,
                           double mark, String requestId)
            throws RemoteException, InvalidMarkException,
            StudentNotFoundException {

        if (requestId == null || requestId.isBlank()) {
            throw new RemoteException("Request ID is required.");
        }

        synchronized (processedRequests) {
            if (processedRequests.contains(requestId)) {
                return;
            }

            marksStore.submitMark(studentId, unitCode, mark);
            processedRequests.add(requestId);
        }

        log("Mark submitted for " + studentId);
    }

    @Override
    public double getMark(String studentId, String unitCode)
            throws RemoteException, StudentNotFoundException {
        return marksStore.getMark(studentId, unitCode);
    }

    @Override
    public void publishMarks(String unitCode)
            throws RemoteException {

        log("Publishing marks for " + unitCode);

        String message = "Marks for " + unitCode + " have been published.";

        listeners.forEach((key, listener) -> {
            if (key.endsWith("_" + unitCode)) {
                notificationPool.submit(() -> {
                    try {
                        Long expiry = leases.get(key);

                        if (expiry == null ||
                                System.currentTimeMillis() > expiry) {
                            removeSubscription(key);
                            return;
                        }

                        listener.onMarksPublished(unitCode, message);

                    } catch (RemoteException e) {
                        log("Removing unreachable subscriber: " + key);
                        removeSubscription(key);
                    }
                });
            }
        });
    }

    @Override
    public void subscribe(String studentId, String unitCode,
                          GradeListener listener,
                          long leaseDurationMillis)
            throws RemoteException, StudentNotFoundException {

        if (listener == null || leaseDurationMillis <= 0) {
            throw new RemoteException("Invalid subscription details.");
        }

        marksStore.validateStudent(studentId);

        String key = studentId + "_" + unitCode;

        listeners.put(key, listener);
        leases.put(key,
                System.currentTimeMillis() + leaseDurationMillis);

        log("Subscriber registered: " + studentId);
    }

    @Override
    public void unsubscribe(String studentId, String unitCode)
            throws RemoteException {

        removeSubscription(studentId + "_" + unitCode);
        log("Subscriber removed: " + studentId);
    }

    private void removeSubscription(String key) {
        listeners.remove(key);
        leases.remove(key);
    }

    private void log(String message) {
        System.out.println(
                "[" + java.time.LocalDateTime.now() + "] " + message);
    }
}

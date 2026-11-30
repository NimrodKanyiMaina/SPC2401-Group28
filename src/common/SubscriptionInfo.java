
package common;

import java.io.Serializable;

public class SubscriptionInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String studentId;
    private final String unitCode;
    private final long leaseExpiry;

    public SubscriptionInfo(String studentId, String unitCode, long leaseExpiry) {
        this.studentId = studentId;
        this.unitCode = unitCode;
        this.leaseExpiry = leaseExpiry;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getUnitCode() {
        return unitCode;
    }

    public long getLeaseExpiry() {
        return leaseExpiry;
    }
}

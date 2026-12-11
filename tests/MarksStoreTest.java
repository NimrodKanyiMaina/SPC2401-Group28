import common.InvalidMarkException;
import common.StudentNotFoundException;
import server.MarksStore;

public class MarksStoreTest {

    public static void main(String[] args) throws Exception {

        MarksStore store = new MarksStore();

        // Test 1: Valid mark
        store.submitMark("KYU001", "SPC2401", 78);
        assert store.getMark("KYU001", "SPC2401") == 78.0;
        System.out.println("PASS: Valid mark submission");

        // Test 2: Invalid mark
        try {
            store.submitMark("KYU001", "SPC2401", 150);
            throw new AssertionError("Invalid mark was accepted");
        } catch (InvalidMarkException e) {
            System.out.println("PASS: Invalid mark rejected");
        }

        // Test 3: Unknown student
        try {
            store.submitMark("KYU999", "SPC2401", 65);
            throw new AssertionError("Unknown student was accepted");
        } catch (StudentNotFoundException e) {
            System.out.println("PASS: Unknown student rejected");
        }

        System.out.println("All unit tests completed.");
    }
}

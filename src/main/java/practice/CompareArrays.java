package practice;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class CompareArrays {
    public static void main(String[] args) {
        String[] expected = {
                "Home", "Profile", "Payment", "Settings"
        };

        String[] actual = {
                "Home", "Profile", "Logout", "Home", "Settings"
        };

        Set<String> expectedSet = new LinkedHashSet<>(Arrays.asList(expected));
        Set<String> actualSet = new LinkedHashSet<>();

        for (String ac : actual) {
            if (!actualSet.add(ac)) {
                System.out.println("Duplicate element is " + ac);
            }
        }

        Set<String> unexpected = new LinkedHashSet<>(actualSet);
        unexpected.removeAll(expectedSet);       // in actual, not in expected

        Set<String> missing = new LinkedHashSet<>(expectedSet);
        missing.removeAll(actualSet);            // in expected, not in actual

        System.out.println("Unexpected element is " + unexpected);
        System.out.println("Missing element is " + missing);






    }
}

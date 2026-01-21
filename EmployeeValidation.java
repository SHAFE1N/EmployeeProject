package validation;

public class EmployeeValidation {

    public static void validate(int age, String dept)
            throws InvalidAgeException, InvalidDeptException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }

        if (!(dept.equalsIgnoreCase("CSE") ||
              dept.equalsIgnoreCase("ECE") ||
              dept.equalsIgnoreCase("EEE") ||
              dept.equalsIgnoreCase("IT"))) {
            throw new InvalidDeptException("Invalid Department");
        }

        System.out.println("Employee details are valid");
    }
}

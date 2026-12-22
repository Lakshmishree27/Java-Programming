/*
 * Topic         : Control Statements (Nested If and Logical Operators)
 * Objective     : Check examination eligibility using multiple conditions with &&, ||, and !.
 * Sample Output :
 * Age and marks are eligible
 * ID condition satisfied
 * Eligible for examination
 */

class Demo {
    public static void main(String[] args) {

        int age = 21;
        int marks = 85;
        boolean hasID = true;
        boolean isBlocked = false;

        if (age >= 18 && marks >= 50) {
            System.out.println("Age and marks are eligible");

            if (hasID || age >= 20) {
                System.out.println("ID condition satisfied");
            }

            if (!isBlocked) {
                System.out.println("Eligible for examination");
            } else {
                System.out.println("Not eligible");
            }

        } else {
            System.out.println("Not eligible");
        }
    }
}

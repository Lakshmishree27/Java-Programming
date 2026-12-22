/*
 * Topic         : Control Statements (If-Else)
 * Objective     : Check whether a given number is odd or even using modulus operator.
 * Sample Output :
 * Odd
 */

class main {
    public static void main(String[] args) {
        int num = 23;
        if (num % 2 != 0) {
            System.out.println("Odd");
        } else {
            System.out.println("Even");
        }
    }
}

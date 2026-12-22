import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {5, 12, 18, 25, 30};
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter target value: ");
        int target = sc.nextInt();

        int foundIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex != -1) {
            System.out.println("Found at index: " + foundIndex);
        } else {
            System.out.println("Not found.");
        }
        sc.close();
    }
}

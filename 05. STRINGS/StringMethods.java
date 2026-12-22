public class StringMethods {
    public static void main(String[] args) {
        String text = "Hello World";

        System.out.println("Length: " + text.length());
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());
        System.out.println("Character at index 4: " + text.charAt(4));
        System.out.println("Substring (0 to 5): " + text.substring(0, 5));
        System.out.println("Contains 'World': " + text.contains("World"));
    }
}

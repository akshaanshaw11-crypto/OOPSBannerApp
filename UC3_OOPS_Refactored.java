public class UC3_OOPS_Refactored {
    public static void main(String[] args) {
        // We define the character segments as individual elements
        // String.join("", ...) merges them without creating multiple intermediate '+' objects
        
        String line1 = String.join("", "  *** ", " *** ", "**** ", "**** ");
        String line2 = String.join("", " * * ", "* * ", "* * ", "* ");
        String line3 = String.join("", " * * ", "* * ", "* * ", "* ");
        String line4 = String.join("", " * * ", "* * ", "**** ", "**** ");
        String line5 = String.join("", " * * ", "* * ", "* ", "   * ");
        String line6 = String.join("", " * * ", "* * ", "* ", "   * ");
        String line7 = String.join("", "  *** ", " *** ", "* ", "**** ");

        // Output remains sequential for now to maintain the 7-line grid requirement
        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);
        System.out.println(line4);
        System.out.println(line5);
        System.out.println(line6);
        System.out.println(line7);
    }
}
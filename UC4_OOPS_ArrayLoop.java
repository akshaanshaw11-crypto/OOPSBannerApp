public class UC4_OOPS_ArrayLoop {
    public static void main(String[] args) {
        // Step 1: Population of the String Array
        // We combine the memory efficiency of String.join with the modularity of Arrays
        String[] bannerLines = {
            String.join("", "  *** ", " *** ", "**** ", "**** "),
            String.join("", " * * ", "* * ", "* * ", "* "),
            String.join("", " * * ", "* * ", "* * ", "* "),
            String.join("", " * * ", "* * ", "**** ", "**** "),
            String.join("", " * * ", "* * ", "* ", "   * "),
            String.join("", " * * ", "* * ", "* ", "   * "),
            String.join("", "  *** ", " *** ", "* ", "**** ")
        };

        // Step 2: Automated Traversal
        // Using an enhanced for-loop (for-each) for cleaner readability
        for (String line : bannerLines) {
            System.out.println(line);
        }
    }
}
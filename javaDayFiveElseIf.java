public class javaDayFiveElseIf {
    public static void main (String[] args) {
        int score = 90;

        if (score >= 70) {
            System.out.println("You passed, you had an A");
        } else if (score >= 60) {
            System.out.println("You passed, you had a B");
        } else if (score >= 50) {
            System.out.println("You passed, you had a C");
        } else {
            System.out.println("You failed.");
        }
    }
}

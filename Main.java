public class Main {
    public static void main(String[] args) {
        Puzzle puzzle = new Puzzle();
        int nbrSafe = puzzle.testSafety("data.txt");
        System.out.println("So, in this example, " + nbrSafe + " reports are safe.");
    }
}
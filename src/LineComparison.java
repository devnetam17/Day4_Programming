import java.util.logging.Logger;

public class LineComparison {
    private static final Logger LOGGER = Logger.getLogger(LineComparison.class.getName());

    public static void main(String[] args) {
        LOGGER.info("Welcome to Line Comparison Computation Program on Master Branch");
        Double firstLength = calculateLength(1, 2, 4, 6);
        Double secondLength = calculateLength(2, 3, 5, 7);
        LOGGER.info("Are both lines equal: " + firstLength.equals(secondLength));
    }

    private static double calculateLength(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }
}
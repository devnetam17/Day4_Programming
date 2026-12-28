import java.util.logging.Logger;

public class LineComparison {
    private static final Logger LOGGER = Logger.getLogger(LineComparison.class.getName());

    public static void main(String[] args) {
        LOGGER.info("Welcome to Line Comparison Computation Program on Master Branch");
        Line firstLine = new Line(new Point(1, 2), new Point(4, 6));
        Line secondLine = new Line(new Point(2, 3), new Point(8, 11));
        LOGGER.info("Length of Line 1: " + firstLine.getLength());
        LOGGER.info("Length of Line 2: " + secondLine.getLength());
        LOGGER.info("Are both lines equal: " + firstLine.equals(secondLine));
        LOGGER.info(compareLines(firstLine, secondLine));
    }

    private static String compareLines(Line firstLine, Line secondLine) {
        int result = firstLine.compareTo(secondLine);
        if (result == 0) {
            return "Line 1 is equal to Line 2";
        }
        if (result > 0) {
            return "Line 1 is greater than Line 2";
        }
        return "Line 1 is less than Line 2";
    }
}
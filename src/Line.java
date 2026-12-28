public class Line implements Comparable<Line> {
    private final Point start;
    private final Point end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    public double getLength() {
        return Math.sqrt(Math.pow(end.x() - start.x(), 2) + Math.pow(end.y() - start.y(), 2));
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Line line && compareTo(line) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(getLength());
    }

    @Override
    public int compareTo(Line other) {
        return Double.compare(getLength(), other.getLength());
    }
}
public class Cell {
    private final int id;
    private final boolean isSafe;

    public Cell(int id, boolean isSafe) {
        this.id = id;
        this.isSafe = isSafe;
    }

    public int getId() {
        return id;
    }

    public boolean isSafe() {
        return isSafe;
    }
}

package creature;

import java.util.Objects;

public class Cell {
    private final int x, y, g;
    private final Cell parentCell;

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
        g = 0;
        parentCell = null;
    }

    Cell(int x, int y, Cell parentCell) {
        this.x = x;
        this.y = y;
        this.parentCell = parentCell;
        g = parentCell.g + 1;

    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    int getG() {
        return g;
    }

    Cell getParentCell() {
        return parentCell;
    }

    int getF(Cell l) {
        return g + (Math.abs(x - l.getX()) + Math.abs(y - l.getY()));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cell cell)) return false;
        return x == cell.x && y == cell.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}

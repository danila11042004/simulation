package creature;

import entity.Entity;
import process.SimProcess;
import enums.Enum_obj;

import java.util.*;

abstract public class Creature extends Entity {

    private final int speed;
    private int hp;
    private final Enum_obj targetType;
    private static final int INFINITY = 99999999;

    Creature(int x, int y, Enum_obj type, SimProcess sim, int speed, int hp, Enum_obj targetType) {
        super(x, y, type, sim);
        this.speed = speed;
        this.hp = hp;
        this.targetType = targetType;
    }

    public int getHp() {
        return hp;
    }

    protected void setHp(int hp) {
        this.hp = hp;
    }

    abstract boolean attemptToEat();

    protected boolean targetAchieved(Cell target) {
        return target != null && ((Math.abs(getX() - target.getX()) == 1 && getY() - target.getY() == 0)
                || (getX() - target.getX() == 0 && Math.abs(getY() - target.getY()) == 1));
    }

    protected Cell getTargetCell() {
        Map.Entry<Cell, Entity> target = null;
        int min = INFINITY;
        for (Map.Entry<Cell, Entity> t : getSimProcess().getEntityLocations().entrySet()) {
            int proximity = Math.abs(getX() - t.getKey().getX()) + Math.abs(getY() - t.getKey().getY());
            if (proximity < min && proximity > 0 && t.getValue().getEntityType() == targetType) {
                target = t;
                min = proximity;
            }
        }
        if (target != null) {
            return target.getKey();
        } else {
            return null;
        }
    }

    private List<Cell> getPath(Cell cell) {
        List<Cell> l = new ArrayList<>();
        while (cell != null) {
            l.add(0, cell);
            cell = cell.getParentCell();
        }
        l.remove(0);
        return l;
    }

    private Cell findInOpenSet(PriorityQueue<Cell> openSet, Cell cell) {
        for (Cell c : openSet) {
            if (c.equals(cell)) {
                return c;
            }
        }
        return null;
    }

    private boolean validCell(int newX, int newY) {
        return newX > -1 && newX < SimProcess.WORLD_SIZE && newY > -1 && newY < SimProcess.WORLD_SIZE &&
                !getSimProcess().getEntityLocations().containsKey(new Cell(newX, newY));
    }

    private List<Cell> algorithmA(Cell target) {
        if (target == null) {
            return null;
        }
        PriorityQueue<Cell> openSet = new PriorityQueue<>(
                Comparator.comparingInt(a -> a.getF(target))
        );
        HashSet<Cell> closedSet = new HashSet<>();
        Cell startCell = new Cell(getX(), getY());
        openSet.add(startCell);
        while (!openSet.isEmpty()) {
            Cell currentCell = openSet.poll();
            closedSet.add(currentCell);
            if ((currentCell.getX() == target.getX() + 1 && currentCell.getY() == target.getY()) ||
                    (currentCell.getX() == target.getX() - 1 && currentCell.getY() == target.getY()) ||
                    (currentCell.getX() == target.getX() && currentCell.getY() == target.getY() + 1) ||
                    (currentCell.getX() == target.getX() && currentCell.getY() == target.getY() - 1)) {
                return getPath(currentCell);
            }
            int[][] move = new int[][]{{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
            for (int[] m : move) {
                int newX = currentCell.getX() + m[0];
                int newY = currentCell.getY() + m[1];
                if (!validCell(newX, newY)) {
                    continue;
                }
                Cell newCell = new Cell(newX, newY, currentCell);
                if (closedSet.contains(newCell)) {
                    continue;
                }
                Cell checkCell = findInOpenSet(openSet, newCell);
                if (checkCell == null) {
                    openSet.add(newCell);
                } else {
                    if (newCell.getG() < checkCell.getG()) {
                        openSet.remove(checkCell);
                        openSet.add(newCell);

                    }
                }
            }
        }
        return null;
    }

    private void movement() {
        int step = 0;
        Cell target = getTargetCell();
        List<Cell> path = algorithmA(target);
        while (step < speed) {
            if (path != null && !path.isEmpty()) {
                setX(path.get(0).getX());
                setY(path.get(0).getY());
                step++;
                path.remove(0);
            } else {
                step++;
            }
        }
    }

    public void makeMove() {
        if (attemptToEat()) {
        } else {
            movement();
        }
    }
}

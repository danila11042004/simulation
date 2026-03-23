package entity;

import creature.Cell;
import process.SimProcess;
import enums.Enum_obj;

abstract public class Entity {
    private final SimProcess simProcess;
    private final Enum_obj entityType;
    private int x, y;

    protected Entity(int x, int y, Enum_obj type, SimProcess sim) {
        this.x = x;
        this.y = y;
        this.entityType = type;
        this.simProcess = sim;
    }

    public SimProcess getSimProcess() {
        return simProcess;
    }

    public Enum_obj getEntityType() {
        return entityType;
    }

    public int getX() {
        return x;
    }

    protected void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    protected void setY(int y) {
        this.y = y;
    }

    public String getIcon() {
        return entityType.icon;
    }

    public Cell getCurrentCell() {
        return new Cell(x, y);
    }


}

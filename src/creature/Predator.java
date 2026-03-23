package creature;

import process.SimProcess;
import enums.Enum_obj;

public class Predator extends Creature {

    private final int powerAttack;

    public Predator(int x, int y, int hp, int speed, int powerAttack, SimProcess sim) {
        super(x, y, Enum_obj.Predator, sim, speed, hp, Enum_obj.Herbivore);
        this.powerAttack = powerAttack;
    }

    @Override
    boolean attemptToEat() {
        Cell target = getTargetCell();
        if (targetAchieved(target)) {
            int remainingHP = ((Creature) getSimProcess().getEntityLocations().get(target)).getHp() - powerAttack;
            if (remainingHP > 0) {
                ((Creature) getSimProcess().getEntityLocations().get(target)).setHp(remainingHP);
            } else {
                getSimProcess().getEntityLocations().remove(target);
                getSimProcess().setHerbivoreCount(getSimProcess().getHerbivoreCount() - 1);
            }
            return true;
        } else {
            return false;
        }
    }

}

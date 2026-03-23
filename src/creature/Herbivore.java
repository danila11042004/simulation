package creature;

import process.SimProcess;
import enums.Enum_obj;

public class Herbivore extends Creature {


    public Herbivore(int x, int y, int hp, int speed, SimProcess sim) {
        super(x, y, Enum_obj.Herbivore, sim, speed, hp, Enum_obj.Grass);

    }


    @Override
    boolean attemptToEat() {
        Cell target = getTargetCell();
        if (targetAchieved(target)) {
            getSimProcess().getEntityLocations().remove(target);
            getSimProcess().setGrassCount(getSimProcess().getGrassCount() - 1);
            return true;
        } else {
            return false;
        }
    }


}

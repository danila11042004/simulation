package object;

import entity.Entity;
import process.SimProcess;
import enums.Enum_obj;

abstract public class Non_live_obj extends Entity {
    Non_live_obj(int x, int y, Enum_obj type, SimProcess sim){
        super(x,y,type,sim);
    }
}

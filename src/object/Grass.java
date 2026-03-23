package object;

import process.SimProcess;
import enums.Enum_obj;

public class Grass extends Non_live_obj {

    public Grass(int x, int y, SimProcess sim) {
        super(x,y,Enum_obj.Grass,sim);
    }
}

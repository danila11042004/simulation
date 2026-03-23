package object;

import process.SimProcess;
import enums.Enum_obj;

public class Rock extends Non_live_obj {
    public Rock(int x, int y, SimProcess sim) {
        super(x,y,Enum_obj.Rock,sim);
    }
}

package object;

import process.SimProcess;
import enums.Enum_obj;

public class Tree extends Non_live_obj{
    public Tree(int x, int y, SimProcess sim) {
        super(x,y,Enum_obj.Tree,sim);
    }
}

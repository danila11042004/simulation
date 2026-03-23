package process;

import entity.Entity;
import creature.Cell;
import creature.Creature;
import creature.Herbivore;
import creature.Predator;
import object.Grass;
import object.Rock;
import object.Tree;

import java.util.*;

public class SimProcess {
    private HashMap<Cell, Entity> entityLocations;
    private String[][] world;
    public static final int WORLD_SIZE=15;
    private static final int OBJECTS_COUNTS=20;
    private static final int COUNT_EXTRA_HERBIVORE=2;
    private static final int COUNT_EXTRA_GRASS=3;
    private int grassCount;
    private int herbivoreCount;
    private int predatorCount;
    Random rand = new Random();

    public HashMap<Cell, Entity> getEntityLocations() {
        return entityLocations;
    }

    public int getGrassCount() {
        return grassCount;
    }

    public void setGrassCount(int grassCount) {
        this.grassCount = grassCount;
    }

    public int getHerbivoreCount() {
        return herbivoreCount;
    }

    public void setHerbivoreCount(int herbivoreCount) {
        this.herbivoreCount = herbivoreCount;
    }
    private void render(){
        for (int i = 0; i < world.length; i++) {
            for (int j = 0; j < world[i].length; j++) {
                if (entityLocations.containsKey(new Cell(i,j))) {
                    world[i][j] = entityLocations.get(new Cell(i,j)).getIcon();
                    System.out.print(world[i][j]);
                } else {
                    world[i][j] = "[]";
                    System.out.print(world[i][j]);
                }
            }
            System.out.println();
        }
        System.out.println();
    }
    public void location() {
        arrangementEntity();
        world = new String[WORLD_SIZE][WORLD_SIZE];
        render();
    }
    public void nextTurn(){
        HashMap<Cell, Entity> copy= new HashMap<>(entityLocations);
        for(Map.Entry<Cell,Entity> ent:copy.entrySet()){
            Entity e= ent.getValue();
            if(e instanceof Creature creature && entityLocations.containsKey(ent.getKey())){
                entityLocations.remove(ent.getKey());
                creature.makeMove();
                entityLocations.put(creature.getCurrentCell(), creature);
            }
        }
        balanceEntity();
        render();
    }
    private Cell getRandomEmptyCell(Random random){
        Cell cell;
        do{
            cell=new Cell(random.nextInt(WORLD_SIZE), random.nextInt(WORLD_SIZE));
        }while (entityLocations.containsKey(cell));
        return cell;
    }
    private void arrangementEntity() {
        entityLocations =new HashMap<>();
        for(int i=0;i<OBJECTS_COUNTS;i++){
            Cell cell= getRandomEmptyCell(rand);
            switch (rand.nextInt(5)){
                case 0:
                    Grass newG = new Grass(cell.getX(), cell.getY(),this);
                    entityLocations.put(newG.getCurrentCell(),newG);
                    grassCount++;
                    break;
                case 1:
                    Rock newR = new Rock(cell.getX(), cell.getY(),this);
                    entityLocations.put(newR.getCurrentCell(),newR);
                    break;
                case 2:
                    Tree newT = new Tree(cell.getX(), cell.getY(),this);
                    entityLocations.put(newT.getCurrentCell(),newT);
                    break;
                case 3:
                    Herbivore newHerb = new Herbivore(cell.getX(),cell.getY(),
                            10, 2,this);
                    entityLocations.put(newHerb.getCurrentCell(),newHerb);
                    herbivoreCount++;
                    break;
                case 4:
                    Predator newPred = new Predator(cell.getX(), cell.getY(),
                            10, 3, 5,this);
                    entityLocations.put(newPred.getCurrentCell(),newPred);
                    predatorCount++;
                    break;
            }
        }
        balanceEntity();
    }
    private void balanceEntity(){
        Cell cell;
        if(herbivoreCount < predatorCount){
            for(int i=0;i<COUNT_EXTRA_HERBIVORE;i++){
                cell= getRandomEmptyCell(rand);
                Herbivore newHerb = new Herbivore(cell.getX(), cell.getY(),
                        10, 2,this);
                entityLocations.put(newHerb.getCurrentCell(),newHerb);
                herbivoreCount++;
            }
        }
        if(grassCount < herbivoreCount){
            for(int i=0;i<COUNT_EXTRA_GRASS;i++){
                cell= getRandomEmptyCell(rand);
                Grass newG = new Grass(cell.getX(), cell.getY(),this);
                entityLocations.put(newG.getCurrentCell(),newG);
                grassCount++;
            }
        }
    }
}

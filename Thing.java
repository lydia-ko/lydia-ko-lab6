import java.util.*;

public abstract class Thing {
    protected int row;
    protected int col;
    protected int dir;
    // lab is the "label" 
    // showing what type of Thing the dot is (either TypeA, TypeB, or TypeC)
    protected char lab;

    // set the parameters 
    public Thing(int row, int col, char lab) {
        this.row = row;
        this.col = col;
        this.lab = lab;
        this.dir = 0;
    }

    // took it from DotChaser
    public void rightTurn() {
        dir = (dir + 1) % 4;
    }

    // took it from Dotchaser
    public void leftTurn() {
        dir = (dir + 3) % 4;
    }

    // took it from DotChaser
    // this is the method that actually moves the dot 
    public void step() {
        final int[] dc = {0, 1, 0, -1}, dr = {1, 0, -1, 0};
        row += dr[dir];
        col += dc[dir];
    }

    // took it from DotChaser
    // this returns the dot's current position and its type (row, col, lab)
    public String toString() {
        return row + " " + col + " " + lab;
    }

    // the reason why its maybe is because whether the Thing turns depends on which type of Thing (e.g., typeA, typeB, typeC) it is following.
    // its also abstract because it is implemented differently for each child class
    public abstract void maybeTurn(Random rand);
}

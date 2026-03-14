// typeC make diagnal motion -- zig zag motion :)

import java.util.*;

public class TypeC extends Thing {
    private boolean turnRight;
    
    public TypeC (int row, int col, char lab) {
        super(row, col, lab);
        turnRight = true;
    }

    public void maybeTurn(Random rand) {

        if (turnRight == true) {
            rightTurn();
        } else {
            leftTurn();
        }

        // flip the boolean after causing the motion
        if (turnRight == true) {
            turnRight = false;
        } else {
            turnRight = true;
        }
    }
}

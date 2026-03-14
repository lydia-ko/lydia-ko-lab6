// TypeB randomly chooses left, right or straight every 10th round.

import java.util.*;

public class TypeB extends Thing {
    private int timeSinceLast;

    public TypeB (int row, int col, char lab) {
        // this is calling the row, col, lab from the parent class Thing
        super(row, col, lab);
        // this is to keep track of how many rounds/whether it has reached the 10th round
        timeSinceLast = 0;
    }

    public void maybeTurn(Random rand) {
        timeSinceLast++;
        if (timeSinceLast == 10) {
            // you need to reset the count once it reaches 10
            // 0 = no turn
            // 1 = right turn
            // 2 = left turn
            timeSinceLast = 0;

            int i = rand.nextInt(3);

            if (i == 1) {
                rightTurn();
            }

            if (i == 2) {
                leftTurn();
            }
        }

    }
}

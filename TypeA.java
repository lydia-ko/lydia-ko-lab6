import java.util.*;

public class TypeA extends Thing {
    
    public TypeA (int row, int col, char lab) {
        // this is calling the row, col, lab from the parent class Thing
        super(row, col, lab);

        public void maybeTurn(Random rand) {
            // took it from dot chaser
            int i = rand.nextInt(3);
            
            if (i == 1) {
                rightTurn(t);
            }

            if (i == 2) {
                leftTurn(t);
            }
        }
    }
}

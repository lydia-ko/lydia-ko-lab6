public abstract class Thing {
    protected int row;
    protected int col;
    protected int dir;
    protected char lab;

    public Thing(int row, int col, char lab) {
        this.row = row;
        this.col = col;
        this.lab = lab;
    }

    
}

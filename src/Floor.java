public class Floor {
    private int level;
    private FloorButton upButton;
    private FloorButton downButton;

    public Floor(int level) {
        this.level = level;
        this.upButton = new FloorButton(Direction.UP);
        this.downButton = new FloorButton(Direction.DOWN);
    }

    public void ringArrivalBell() {
        System.out.println(level + ". katta zil çaldı: DİNG!");
    }

    public int getLevel() {
        return level;
    }
}
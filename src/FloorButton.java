public class FloorButton extends Button {
    private Direction direction;

    public FloorButton(Direction direction) {
        this.direction = direction;
    }

    public Direction getDirection() {
        return direction;
    }
}
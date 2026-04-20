public class ElevatorButton extends Button {
    private int destinationFloor;

    public ElevatorButton(int destinationFloor) {
        this.destinationFloor = destinationFloor;
    }

    public int getDestinationFloor() {
        return destinationFloor;
    }
}
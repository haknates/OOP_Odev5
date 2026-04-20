import java.util.ArrayList;
import java.util.List;

public class Elevator {
    private int id;
    private int currentFloor;
    private int capacity;
    private Direction currentDirection;
    private DoorStatus doorStatus;
    private List<ElevatorButton> controlPanel;
    private List<Passenger> passengers;

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = 1;
        this.capacity = 6;
        this.currentDirection = Direction.IDLE;
        this.doorStatus = DoorStatus.CLOSED;
        this.controlPanel = new ArrayList<>();
        this.passengers = new ArrayList<>();

        for (int i = 1; i <= 12; i++) {
            controlPanel.add(new ElevatorButton(i));
        }
    }

    public void openDoor() {
        this.doorStatus = DoorStatus.OPEN;
    }

    public void closeDoor() {
        this.doorStatus = DoorStatus.CLOSED;
    }

    public void move(int targetFloor) {
        this.currentDirection = (targetFloor > currentFloor) ? Direction.UP : Direction.DOWN;
        this.currentFloor = targetFloor;
        this.currentDirection = Direction.IDLE;
    }

    public boolean addPassenger(Passenger passenger) {
        if (passengers.size() < capacity) {
            passengers.add(passenger);
            return true;
        }
        return false;
    }

    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }
}
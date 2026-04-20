import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Simulator {
    private List<Elevator> elevators;
    private List<Floor> floors;
    private int clockTime;
    private Random randomGenerator;

    public Simulator() {
        this.elevators = new ArrayList<>();
        this.floors = new ArrayList<>();
        this.clockTime = 0;
        this.randomGenerator = new Random();

        for (int i = 1; i <= 5; i++) {
            elevators.add(new Elevator(i));
        }

        for (int i = 1; i <= 12; i++) {
            floors.add(new Floor(i));
        }
    }

    public void tick() {
        clockTime++;
        System.out.println("[" + clockTime + "] Zaman ilerledi.");
    }

    public Passenger generateRandomPassenger() {
        int id = randomGenerator.nextInt(1000);
        int source = randomGenerator.nextInt(12) + 1;
        int dest = randomGenerator.nextInt(12) + 1;
        while (source == dest) {
            dest = randomGenerator.nextInt(12) + 1;
        }
        return new Passenger(id, source, dest);
    }

    public void dispatchElevator(int sourceFloor) {
        Elevator closestElevator = elevators.get(0);
        int minDistance = Math.abs(closestElevator.getCurrentFloor() - sourceFloor);

        for (Elevator e : elevators) {
            int distance = Math.abs(e.getCurrentFloor() - sourceFloor);
            if (distance < minDistance) {
                closestElevator = e;
                minDistance = distance;
            }
        }

        closestElevator.move(sourceFloor);
        floors.get(sourceFloor - 1).ringArrivalBell();
        closestElevator.openDoor();
    }
}
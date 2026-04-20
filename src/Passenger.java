public class Passenger {
    private int id;
    private int sourceFloor;
    private int destinationFloor;

    public Passenger(int id, int sourceFloor, int destinationFloor) {
        this.id = id;
        this.sourceFloor = sourceFloor;
        this.destinationFloor = destinationFloor;
    }

    public int getSourceFloor() {
        return sourceFloor;
    }

    public int getDestinationFloor() {
        return destinationFloor;
    }
}
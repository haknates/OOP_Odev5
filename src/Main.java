public class Main {
    public static void main(String[] args) {
        Simulator simulator = new Simulator();

        System.out.println("--- Asansör Simülasyonu Başlatıldı ---");
        simulator.tick();

        Passenger p1 = simulator.generateRandomPassenger();
        System.out.println("Sistem: Yeni yolcu belirdi. Bulunduğu kat: " + p1.getSourceFloor() + ", Hedef kat: " + p1.getDestinationFloor());

        System.out.println("Sistem: Asansör çağrılıyor...");
        simulator.dispatchElevator(p1.getSourceFloor());

        simulator.tick();

        Passenger p2 = simulator.generateRandomPassenger();
        System.out.println("Sistem: Yeni yolcu belirdi. Bulunduğu kat: " + p2.getSourceFloor() + ", Hedef kat: " + p2.getDestinationFloor());

        System.out.println("Sistem: Asansör çağrılıyor...");
        simulator.dispatchElevator(p2.getSourceFloor());

        simulator.tick();
    }
}
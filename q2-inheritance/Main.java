// Henry Ofosuhene 22490019 q2-inheritance

public class Main {

    public static void main(String[] args) {

        Vehicle vehicle = new Vehicle("GR-1234-24", 15, 10.00);
        Trotro trotro = new Trotro(
                "GT-2345-24", 18, 8.00, "Madina - Accra"
        );
        Taxi taxi = new Taxi("GT-3456-24", 12.00, true);
        IntercityBus intercityBus = new IntercityBus(
                "GR-4567-24", 50, 25.00, "City Express"
        );
        VipBus vipBus = new VipBus(
                "GR-5678-24", 40, 30.00, "VIP Jeoun", true
        );

        double distance = 20.0;

        System.out.println("TRANSPORT VEHICLE DETAILS");
        System.out.println(vehicle.getDetails());
        System.out.println(trotro.getDetails());
        System.out.println(taxi.getDetails());
        System.out.println(intercityBus.getDetails());
        System.out.println(vipBus.getDetails());

        System.out.println();
        System.out.println("FARE FOR " + distance + " KM");
        System.out.printf("Vehicle fare: GHS %.2f%n",
                vehicle.calculateFare(distance));
        System.out.printf("Trotro fare: GHS %.2f%n",
                trotro.calculateFare(distance));
        System.out.printf("Taxi fare: GHS %.2f%n",
                taxi.calculateFare(distance));
        System.out.printf("Intercity bus fare: GHS %.2f%n",
                intercityBus.calculateFare(distance));
        System.out.printf("VIP bus fare: GHS %.2f%n",
                vipBus.calculateFare(distance));

        System.out.println();
        System.out.println("Intercity bus company: "
                + intercityBus.getCompany());
        System.out.println("VIP bus company: "
                + vipBus.getCompany());
    }
}

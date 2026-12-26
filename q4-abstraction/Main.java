// Henry Ofosuhene 22490019 q4-abstraction
public class Main {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new SmsNotification("0209876543", "A".repeat(161)));
        service.add(new SmsNotification("12345", "This one has a bad number."));
        service.add(new EmailNotification("ama@uni.edu.gh", "Your exam timetable has been published online."));
        service.add(new EmailNotification("kofi.uni@edu", "This address is invalid."));
        service.add(new PushNotification("tok_abc12345", "Fees are due on Friday."));
        service.add(new PushNotification("tok_1", "This token is too short."));

        System.out.println("--- Sending ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("--- Scheduling ---");
        service.scheduleAll("2027-01-11 08:00");
    }
}

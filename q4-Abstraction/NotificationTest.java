public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new EmailNotification("ama@st.example.edu.gh",
                "Your exam timetable has been published on the portal."));
        service.add(new PushNotification("tok_a1b2c3d4", "Library closes at 6 pm."));
        service.add(new SmsNotification("12345", "This number is invalid."));
        service.add(new SmsNotification("0209876543",
                "Registration reminder. ".repeat(10))); // 230 characters

        System.out.println("--- Sending ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("\n--- Scheduling ---");
        service.scheduleAll("2027-01-11 08:00");
    }
}

// Name: Anastasia Akwaako Sakyi | Student ID: 22482932 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your results have been released."));
        service.add(new PushNotification("tok_abc12345", "Library closes at 9pm today."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new SmsNotification("0209876543", "A".repeat(200)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-10 08:00");
    }
}

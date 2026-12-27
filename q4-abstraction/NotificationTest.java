// Name: Elim Abeiku Aduayaw
// Student ID: 22462691
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        String longMessage = "Dear student, the DCIT 201 lab session for this week has been moved from "
                + "Tuesday to Thursday at 2pm in the main computer lab. Please bring your laptop "
                + "and your student ID card, and be there on time.";

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lecture starts at 9am"));
        service.add(new SmsNotification("0559876543", longMessage));
        service.add(new SmsNotification("12345", "This one should fail"));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment 1 results have been released"));
        service.add(new EmailNotification("kofi.ug.edu.gh", "This one should fail"));
        service.add(new PushNotification("tok_abc12345", "Registration closes on Friday"));
        service.add(new PushNotification("tok_abc", "This one should fail"));

        System.out.println("Long SMS length: " + longMessage.length() + " characters");

        System.out.println("\n--- Send all ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("\n--- Schedule all ---");
        service.scheduleAll("2027-01-15 08:00");
    }
}

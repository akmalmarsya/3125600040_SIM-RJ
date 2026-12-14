public class EmailNotifier implements Notifiable {
    @Override
    public void sendNotification(String recipient, String message) {
        System.out.println("[SIMULASI EMAIL] Tujuan: " + recipient);
        System.out.println("Pesan: " + message);
    }
}

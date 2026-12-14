public class ConsoleNotifier implements Notifiable {
    @Override
    public void sendNotification(String recipient, String message) {
        System.out.println("[NOTIFIKASI] Kepada " + recipient + ": " + message);
    }
}

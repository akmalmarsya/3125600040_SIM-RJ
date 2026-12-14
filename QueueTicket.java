public class QueueTicket {
    private int queueNumber;
    private String status;

    public QueueTicket(int queueNumber) {
        this.queueNumber = queueNumber;
        this.status = "MENUNGGU";
    }

    public int getQueueNumber() {
        return queueNumber;
    }

    public String getStatus() {
        return status;
    }

    public void markCompleted() {
        status = "SELESAI";
    }
}

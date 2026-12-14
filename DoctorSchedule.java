import java.time.LocalDate;

public class DoctorSchedule {
    private LocalDate date;
    private String time;
    private int capacity;
    private int bookedCount;

    public DoctorSchedule(LocalDate date, String time, int capacity) {
        this.date = date;
        this.time = time;
        this.capacity = capacity;
        this.bookedCount = 0;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBookedCount() {
        return bookedCount;
    }

    public boolean hasAvailableSlot() {
        return bookedCount < capacity;
    }

    public void bookSlot() {
        if (!hasAvailableSlot()) {
            throw new IllegalStateException("Kuota jadwal sudah penuh.");
        }
        bookedCount++;
    }

    public void releaseSlot() {
        if (bookedCount > 0) {
            bookedCount--;
        }
    }

    @Override
    public String toString() {
        return date + " | " + time + " | Kuota tersisa: "
                + (capacity - bookedCount) + "/" + capacity;
    }
}


class _3 {

    private int hours;
    private int minutes;
    private int seconds;

    // Constructor
    public _3(int h, int m, int s) {
        this.hours = h;
        this.minutes = m;
        this.seconds = s;
        normalizeTime();
    }

    // Add seconds
    public void addSeconds(int sec) {
        this.seconds += sec;
        normalizeTime();
    }

    // Subtract seconds
    public void subtractSeconds(int sec) {
        this.seconds -= sec;
        normalizeTime();
    }

    // Normalize time (adjust sec → min → hr)
    private void normalizeTime() {

        // Handle seconds overflow & underflow
        if (seconds >= 60 || seconds < 0) {
            minutes += seconds / 60;
            seconds = seconds % 60;

            if (seconds < 0) {
                seconds += 60;
                minutes--;
            }
        }

        // Handle minutes overflow & underflow
        if (minutes >= 60 || minutes < 0) {
            hours += minutes / 60;
            minutes = minutes % 60;

            if (minutes < 0) {
                minutes += 60;
                hours--;
            }
        }

        // Optional: Prevent negative time
        if (hours < 0) {
            hours = 0;
            minutes = 0;
            seconds = 0;
        }
    }

    // Print time
    public void display() {
        System.out.printf("%02d:%02d:%02d\n", hours, minutes, seconds);
    }

    public class TimeDemo {

        public static void main(String[] args) {

            _3 t = new _3(1, 59, 50);
            System.out.print("Initial Time: ");
            t.display();

            t.addSeconds(20);
            System.out.print("After Adding 20 Seconds: ");
            t.display();

            t.subtractSeconds(100);
            System.out.print("After Subtracting 100 Seconds: ");
            t.display();
        }
    }
}

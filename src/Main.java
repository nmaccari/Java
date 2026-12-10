import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {
        Timer timer = new Timer();
        TimerTask task = new Interval();
        Frame frame=new Frame();

        timer.schedule(task, 1000, 3000);
    }
}

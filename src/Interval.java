import java.util.TimerTask;

class Interval extends TimerTask
{
    public static Frame frame=new Frame();
    public static int i = 0;
    public void run()
    {
        //Frame frame=new Frame();
        if (i<5){
            frame.run(800,600,false);

        }else if (i<12){
            frame.run(800,600,true);
        }else{
            return;
        }
        i++;

    }
}
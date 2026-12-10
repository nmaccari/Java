
import javax.sound.midi.*;
import javax.swing.*;
import java.awt.*;


public class Frame extends JPanel {
    JFrame frame = new JFrame("Searching the night sky");
    int size=0;
    public void  run(int width,int height, boolean stop) {

            sound(stop);
            if (stop) size++;
            StarGenerator panel = new StarGenerator(stop,size);

            panel.setBackground(Color.BLACK);

            frame.setSize(width, height);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.getContentPane().add(panel, BorderLayout.CENTER);
            frame.setVisible(true);

    }
    private void sound(boolean stop){
        try{
            /* Create a new Sythesizer and open it. Most of
             * the methods you will want to use to expand on this
             * example can be found in the Java documentation here:
             * https://docs.oracle.com/javase/7/docs/api/javax/sound/midi/Synthesizer.html
             */
            Synthesizer midiSynth = MidiSystem.getSynthesizer();
            midiSynth.open();

            //get and load default instrument and channel lists
            Instrument[] instr = midiSynth.getDefaultSoundbank().getInstruments();
            MidiChannel[] mChannels = midiSynth.getChannels();

            midiSynth.loadInstrument(instr[0]);//load an instrument

            if(stop){
                for (int x=0;x<3;x++){
                    mChannels[0].noteOn(65 + x, 100 +x);//On channel 0, play note number 60 with velocity 100
                    mChannels[0].noteOff(30+ x);//turn of the note
                }

            }else{
                mChannels[0].noteOn(30, 100);//On channel 0, play note number 60 with velocity 100
                mChannels[0].noteOff(10);//turn of the note
            }
        } catch (MidiUnavailableException e) {
            e.printStackTrace();
        }
    }


}


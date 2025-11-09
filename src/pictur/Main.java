//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package pictur;


import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamResolution;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Main{


    public static void main(String[] args) throws IOException {

        Webcam webcam = Webcam.getDefault();


        for (Dimension supportedSizes : webcam.getViewSizes()) {
            System.out.println(supportedSizes);
        }

        webcam.setViewSize(new Dimension(640, 480));
        //webcam.setViewSize(WebcamResolution.VGA.getSize());


        webcam.open();
        ImageIO.write(webcam.getImage(), "PNG", new File("FirstCapture.png"));
        webcam.close();
    }
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.





}

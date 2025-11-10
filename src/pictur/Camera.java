package pictur;

import com.github.sarxos.webcam.Webcam;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.text.SimpleDateFormat;



public class Camera extends JPanel {

    JButton capture = new JButton("Capture");


    public Camera() {



        add(capture, BorderLayout.SOUTH);
        capture.addActionListener(e -> {
            try {
                takePicture();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
    }




    Image simulate() {
        Webcam webcam = Webcam.getDefault();
        webcam.setViewSize(new Dimension(640, 480));

        webcam.open();



        return webcam.getImage();
    }



    void takePicture() throws IOException {
        Webcam webcam = Webcam.getDefault();

        Date dateNow = new Date();

        SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy HH:mm:ss");
        String timestamp = sdf.format(dateNow);

        webcam.setViewSize(new Dimension(640, 480));
        //webcam.setViewSize(WebcamResolution.VGA.getSize());

        webcam.open();
        ImageIO.write(webcam.getImage(), "PNG", new File("Capture_" + timestamp + ".png"));
        webcam.close();
    }

}

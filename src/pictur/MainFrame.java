package pictur;


import javax.swing.*;
import java.awt.*;



public class MainFrame {

    private JFrame frame;

    public MainFrame() {
        initialize();
    }

    public void initialize() {
        frame = new JFrame("Picture Processing Application");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setResizable(true);
        frame.setSize(1024, 768);
        frame.setLocationRelativeTo(null);




        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panel.setBackground(Color.RED);



        Button butten = new Button("Start");
        butten.setBackground(Color.WHITE);
        panel.add(butten);


        frame.add(panel, BorderLayout.NORTH);


        frame.setVisible(true);
    }

}
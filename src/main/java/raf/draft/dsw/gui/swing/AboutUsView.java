package raf.draft.dsw.gui.swing;

import javax.swing.JTextPane;
import javax.swing.*;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.*;

public class AboutUsView extends JFrame
{
    JTextPane t1 = new JTextPane();
    JTextPane t2 = new JTextPane();
    StyledDocument doc1 = t1.getStyledDocument();
    SimpleAttributeSet center1 = new SimpleAttributeSet();
    StyledDocument doc2 = t2.getStyledDocument();

    ImageIcon image1;
    ImageIcon image2;
    JLabel imageLabel1;
    JLabel imageLabel2;
    JPanel p1 = new JPanel();
    JPanel p2 = new JPanel();
    JPanel p3 = new JPanel();
    public AboutUsView()  {
        initialize();
        addElements();
    }

    private void addElements() {



        StyleConstants.setAlignment(center1, StyleConstants.ALIGN_CENTER);
        doc1.setParagraphAttributes(0, doc1.getLength(), center1, false);
        t1.setText("Nikola Vasiljevic 68/24SI");
        t1.setEditable(false);
        t1.setFont(new Font("Arial", Font.PLAIN, 18));
        t1.setOpaque(false);


        StyleConstants.setAlignment(center1, StyleConstants.ALIGN_CENTER);
        doc2.setParagraphAttributes(0, doc2.getLength(), center1, false);
        t2.setText("Vojislav Popovic 121/24SI");
        t2.setEditable(false);
        t2.setFont(new Font("Arial", Font.PLAIN, 18));
        t2.setOpaque(false);

        image1 = new ImageIcon(getClass().getClassLoader().getResource("images/NikolaVSlika.jpg"));
        Image imageScaled = image1.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        image1 = new ImageIcon(imageScaled);
        image2 = new ImageIcon(getClass().getClassLoader().getResource("images/VojaSlika.jpg"));
        Image imageScaled2 = image2.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        image2 = new ImageIcon(imageScaled2);
        JLabel imageLabel1 = new JLabel(image1,JLabel.CENTER);
        JLabel imageLabel2 = new JLabel(image2, JLabel.CENTER);

        p1.setLayout(new BoxLayout(p1,BoxLayout.Y_AXIS));
        p2.setLayout(new BoxLayout(p2,BoxLayout.Y_AXIS));
        p3.setLayout(new BoxLayout(p3,BoxLayout.X_AXIS));
        p1.add(t1);
        p1.add(imageLabel1);
        p2.add(t2);
        p2.add(imageLabel2);
        p1.setOpaque(false);
        p2.setOpaque(false);
        p3.add(p1);
        p3.add(p2);
        p3.setOpaque(false);



        JPanel gradientPanel = new JPanel();
        gradientPanel.setBackground(Color.LIGHT_GRAY);
        gradientPanel.setLayout(new BorderLayout());
        gradientPanel.add(p3, BorderLayout.CENTER);


        this.add(gradientPanel, BorderLayout.CENTER);
        this.pack();
        this.setResizable(false);
    }


    private void initialize() {
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screnSize= kit.getScreenSize();
        int screenheight = screnSize.height;
        int sreenwidth = screnSize.width;
        setSize(sreenwidth/2, screenheight/2);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("About us");

    }
}

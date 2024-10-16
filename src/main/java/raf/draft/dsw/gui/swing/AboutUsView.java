package raf.draft.dsw.gui.swing;
import javax.swing.JTextPane;
import javax.swing.*;
import java.awt.*;

public class AboutUsView extends JFrame
{
    public AboutUsView()  {
        initialize();
        addElements();
    }

    private void addElements() {
        JTextPane t1 = new JTextPane();
        t1.setText("Nikola Vasiljevic 68/24SI");
        JTextPane t2 = new JTextPane();
        t2.setText("Vojislav Popovic");

        JPanel p1 = new JPanel();
        p1.setLayout(new BorderLayout());
        p1.add(t1, BorderLayout.NORTH);
        p1.add(t2, BorderLayout.SOUTH);
        this.add(p1,BorderLayout.CENTER);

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

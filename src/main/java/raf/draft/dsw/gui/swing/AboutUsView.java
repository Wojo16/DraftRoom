package raf.draft.dsw.gui.swing;
import raf.draft.dsw.controller.ExitAction;

import javax.swing.JTextPane;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.*;

public class AboutUsView extends JFrame
{
    public AboutUsView()  {
        initialize();
        addElements();
    }

    private void addElements() {
        JTextPane t1 = new JTextPane();

        StyledDocument doc = t1.getStyledDocument();
        SimpleAttributeSet center = new SimpleAttributeSet();


        StyleConstants.setAlignment(center, StyleConstants.ALIGN_CENTER);
        doc.setParagraphAttributes(0, doc.getLength(), center, false);

        t1.setText("Nikola Vasiljevic 68/24SI"+"\n"+"Vojislav Popovic");
        t1.setEditable(false);
        t1.setFont(new Font("Arial", Font.PLAIN, 20));
        t1.setOpaque(false);
        t1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel p1 = new JPanel();
        p1.setLayout(new BorderLayout());
        p1.add(t1, BorderLayout.NORTH);
        this.add(p1,BorderLayout.CENTER);
        this.setBackground(Color.BLUE);
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20)); // Margine
        contentPanel.setOpaque(false); // Transparentan panel
        contentPanel.add(t1, BorderLayout.CENTER); // Dodavanje teksta na panel

        JPanel gradientPanel = new JPanel();
        gradientPanel.setBackground(Color.LIGHT_GRAY);
        gradientPanel.setLayout(new BorderLayout());
        gradientPanel.add(contentPanel, BorderLayout.CENTER);

        // Dodavanje panela u prozor
        this.add(gradientPanel, BorderLayout.CENTER);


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

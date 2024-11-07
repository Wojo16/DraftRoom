package raf.draft.dsw.model.structures;

import com.sun.tools.javac.Main;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.tree.treeobserver.TreeObserver;
import raf.draft.dsw.gui.swing.tree.treeobserver.TreePublisher;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.Leaf;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

@Getter
@Setter
public class Room extends Leaf implements TreeObserver {
    JPanel panelRoom;
    Icon icon ;
    public Room(String ime) {
        super(ime);



        panelRoom = new JPanel();
        panelRoom.setBackground(Color.GRAY);
        panelRoom.setPreferredSize(new Dimension(800, 600));

        Image img = new ImageIcon("/images/addroom.png").getImage();
        Image newImg = img.getScaledInstance(30, 30, Image.SCALE_DEFAULT);
        icon = new ImageIcon(newImg);
        MainFrame.getInstance().getTabbedPane().addTab(ime,icon,panelRoom);
        MainFrame.getInstance().getTabPublisher().addObserver(this);


    }

    @Override
    public void display() {

    }

    @Override
    public void update(String message) {
        System.out.println("Tab '" + this.getIme() + "' received update: " + message);
        if (message.equals("Node deleted")) {
            MainFrame.getInstance().getTabbedPane().remove(this.panelRoom);
        } else if (message.equals("Node changed")) {
            // Logika za ažuriranje taba
        }
    }
}

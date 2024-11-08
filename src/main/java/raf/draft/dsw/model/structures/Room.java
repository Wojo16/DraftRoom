package raf.draft.dsw.model.structures;

import com.sun.tools.javac.Main;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.tree.treeobserver.TreeObserver;
import raf.draft.dsw.gui.swing.tree.treeobserver.TreePublisher;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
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
    Color color ;
    int indexTab ;
    public Room(String ime,DraftNode parent) {
        super(ime,parent);


        panelRoom = new JPanel();
        System.out.println(parent);
        if(parent instanceof Building){
            color = ((Building) parent).getColor();
        }else color = Color.WHITE;



        Image img = new ImageIcon("/images/interior-design.png").getImage();
        Image newImg = img.getScaledInstance(30, 30, Image.SCALE_DEFAULT);
        icon = new ImageIcon(newImg);
        MainFrame.getInstance().getTabbedPane().addTab(ime,icon,panelRoom);
        ApplicationFramework.getInstance().getTabPublisher().addObserver(this);

        indexTab = MainFrame.getInstance().getTabbedPane().indexOfTab(getIme());
        MainFrame.getInstance().getTabbedPane().setBackgroundAt(indexTab,color);
        panelRoom.setPreferredSize(new Dimension(800, 600));


    }

    @Override
    public void display() {

    }

    @Override
    public void update(String message,DraftNode node) {
        if(this.equals(node)){
            System.out.println("Tab '" + this.getIme() + "' received update: " + message);
            if (message.equals("Node deleted")) {
                MainFrame.getInstance().getTabbedPane().remove(this.panelRoom);
            }


        }

    }
}

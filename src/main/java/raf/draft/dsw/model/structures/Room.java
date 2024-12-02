package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.nodes.Leaf;

import javax.swing.*;
import java.awt.*;

@Getter
@Setter
public class Room extends DraftNodeComposite {
    Icon icon ;
    Color color;
    private int dimX;
    private int dimY;
    public Room(String ime,DraftNode parent) {
        super(ime,parent);
        this.dimX =0;
        this.dimY =0;
        if(parent instanceof Building){
            color = ((Building) parent).getColor();
        }else color = Color.WHITE;

        Image img = new ImageIcon("/images/interior-design.png").getImage();
        Image newImg = img.getScaledInstance(30, 30, Image.SCALE_DEFAULT);
        icon = new ImageIcon(newImg);


    }
    public void setdIMENSIONS(int dimX,int dimY){
        this.dimX = dimX;
        this.dimY = dimY;
    }


}

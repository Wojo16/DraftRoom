package raf.draft.dsw.gui.swing.tree.view;

import lombok.NoArgsConstructor;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.structures.*;
import raf.draft.dsw.model.structures.roomelements.*;

import javax.swing.*;
import javax.swing.tree.DefaultTreeCellRenderer;
import java.awt.*;
import java.net.URL;
@NoArgsConstructor
public class DraftTreeCellRenderer extends DefaultTreeCellRenderer {
    public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel, boolean expanded, boolean leaf, int row, boolean hasFocus) {
        super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);
        URL imageURL = null;
        if(((DraftTreeItem)value).getDraftNode() instanceof ProjectExplorer){
            imageURL = getClass().getResource("/images/Folder.png");
        } else if (((DraftTreeItem)value).getDraftNode()instanceof Project) {
            imageURL = getClass().getResource("/images/Project.png");
        }else if (((DraftTreeItem)value).getDraftNode()instanceof Building) {
            imageURL = getClass().getResource("/images/Building.png");
        }else if (((DraftTreeItem)value).getDraftNode()instanceof Room) {
            imageURL = getClass().getResource("/images/Room.png");
        }else if(((DraftTreeItem)value).getDraftNode()instanceof Bed){
            imageURL = getClass().getResource("/images/Bed.png");
        }else if(((DraftTreeItem)value).getDraftNode()instanceof Bath){
            imageURL = getClass().getResource("/images/Bath.png");
        }else if(((DraftTreeItem)value).getDraftNode()instanceof Boiler){
            imageURL = getClass().getResource("/images/Boiler.png");
        }else if(((DraftTreeItem)value).getDraftNode()instanceof Door){
            imageURL = getClass().getResource("/images/Door.png");
        }else if(((DraftTreeItem)value).getDraftNode()instanceof Wardrobe){
            imageURL = getClass().getResource("/images/Wardrobe.png");
        }else if(((DraftTreeItem)value).getDraftNode()instanceof Sink){
            imageURL = getClass().getResource("/images/Sink.png");
        }else if(((DraftTreeItem)value).getDraftNode()instanceof Table){
            imageURL = getClass().getResource("/images/Table.png");
        }else if(((DraftTreeItem)value).getDraftNode()instanceof Toilet){
            imageURL = getClass().getResource("/images/Toilet.png");
        }else if(((DraftTreeItem)value).getDraftNode()instanceof WashingMachine){
            imageURL = getClass().getResource("/images/WashingMachine.png");
        }
        ImageIcon icon = null;
        if(imageURL != null){
            icon = new ImageIcon(imageURL);
        }
        Image scaledImage = icon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        setIcon(scaledIcon);
      return this;
    }

}

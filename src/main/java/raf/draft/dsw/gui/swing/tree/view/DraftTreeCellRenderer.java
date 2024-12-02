package raf.draft.dsw.gui.swing.tree.view;

import lombok.NoArgsConstructor;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.structures.*;
import raf.draft.dsw.model.structures.roomelements.RoomElement;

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
            imageURL = getClass().getResource("/images/folder.png");
        } else if (((DraftTreeItem)value).getDraftNode()instanceof Project) {
            imageURL = getClass().getResource("/images/project.png");
        }else if (((DraftTreeItem)value).getDraftNode()instanceof Building) {
            imageURL = getClass().getResource("/images/museum.png");
        }else if (((DraftTreeItem)value).getDraftNode()instanceof Room) {
            imageURL = getClass().getResource("/images/interior-design.png");
        }else if(((DraftTreeItem)value).getDraftNode()instanceof RoomElement){
            imageURL = getClass().getResource("/images/interior-design.png");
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

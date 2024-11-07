package raf.draft.dsw.gui.swing.tree.treeobserver;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
public class TabPublisher implements TreePublisher{
    private List<TreeObserver> observers = new ArrayList<>();
    @Override
    public void addObserver(TreeObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(TreeObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message,DraftNode draftNode) {
        for (TreeObserver observer : observers) {
            if(observer.equals(draftNode)){
            observer.update(message);
            MainFrame.getInstance().getTabPublisher().removeObserver(observer);
            return;}
        }
    }
    public void TabIsRemoved(DraftNode draftNode) {
        notifyObservers("Node deleted",draftNode);
    }

    public void TabIsChanged(DraftNode draftNode) {
        notifyObservers("Node changed",draftNode);
    }
}

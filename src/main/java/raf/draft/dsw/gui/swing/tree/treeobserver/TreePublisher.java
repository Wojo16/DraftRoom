package raf.draft.dsw.gui.swing.tree.treeobserver;

import raf.draft.dsw.model.nodes.DraftNode;

import java.util.ArrayList;
import java.util.List;

public interface TreePublisher {
    void addObserver(TreeObserver observer);     // Dodaje observera
    void removeObserver(TreeObserver observer);  // Uklanja observera
    void notifyObservers(String message,DraftNode node);
}

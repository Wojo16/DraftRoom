package raf.draft.dsw.controller.observer.treeobserver;

import raf.draft.dsw.model.nodes.DraftNode;

public interface TreePublisher {
    void addObserver(TreeObserver observer);     // Dodaje observera
    void removeObserver(TreeObserver observer);  // Uklanja observera
    void notifyObservers(String message,DraftNode node);
}

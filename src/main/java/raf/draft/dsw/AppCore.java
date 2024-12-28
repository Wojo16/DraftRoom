package raf.draft.dsw;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.core.GUI;
import raf.draft.dsw.gui.swing.SwingGUI;
import raf.draft.dsw.model.repository.DraftRoomExplorerImplementation;
import raf.draft.dsw.model.repository.DraftRoomRepository;

public class AppCore {
    public static void main(String[] args) {
        ApplicationFramework appCore = ApplicationFramework.getInstance();
        DraftRoomRepository draftRoomRepository= new DraftRoomExplorerImplementation();
        GUI gui = new SwingGUI();
        appCore.initialize(gui,draftRoomRepository);
        appCore.run();
    }
}
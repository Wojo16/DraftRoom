package raf.draft.dsw.core;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.repository.DraftRoomRepository;
@Getter
@Setter
public class ApplicationFramework {
    //buduca polja za model celog projekta
   private static ApplicationFramework instance;
   protected DraftRoomRepository draftRoomRepository;
    private  ApplicationFramework(){

    }
    public void initialize(DraftRoomRepository draftRoomRepository){
        this.draftRoomRepository = draftRoomRepository;
        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.setVisible(true);

    }

    public static ApplicationFramework getInstance() {
        if(instance == null) instance = new ApplicationFramework();
        return instance;
    }
}

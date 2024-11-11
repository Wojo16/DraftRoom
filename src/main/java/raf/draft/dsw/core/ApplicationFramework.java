package raf.draft.dsw.core;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.messagegenerator.Logger;
import raf.draft.dsw.controller.messagegenerator.LoggerFactory;
import raf.draft.dsw.model.messages.MessageGenerator;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.repository.DraftRoomRepository;
import raf.draft.dsw.model.structures.TabPublisher;

@Getter
@Setter
public class ApplicationFramework {
    //buduca polja za model celog projekta
   private static ApplicationFramework instance;
   protected DraftRoomRepository draftRoomRepository;
   protected MessageGenerator messageGenerator;

    protected TabPublisher tabPublisher;
    private  ApplicationFramework(){

    }
    public void initialize(DraftRoomRepository draftRoomRepository){
        tabPublisher = new TabPublisher();
        messageGenerator = new MessageGenerator();
        Logger consoleLogger = LoggerFactory.createLogger("CONSOLE");
        Logger fileLogger = LoggerFactory.createLogger("FILE");
        messageGenerator.registerSubscriber(consoleLogger);
        messageGenerator.registerSubscriber(fileLogger);
        this.draftRoomRepository = draftRoomRepository;
        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.setVisible(true);
        tabPublisher.addObserver(mainFrame.getProjectView());

    }

    public static ApplicationFramework getInstance() {
        if(instance == null) instance = new ApplicationFramework();
        return instance;
    }
}

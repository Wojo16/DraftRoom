package raf.draft.dsw.core;

import com.sun.source.doctree.SerialTree;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.messagegenerator.Logger;
import raf.draft.dsw.controller.messagegenerator.LoggerFactory;
import raf.draft.dsw.gui.swing.view.TabPane;
import raf.draft.dsw.model.messages.MessageGenerator;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.repository.DraftRoomRepository;

@Getter
@Setter
public class ApplicationFramework {
    //buduca polja za model celog projekta
   private static ApplicationFramework instance;
   protected DraftRoomRepository draftRoomRepository;
   protected MessageGenerator messageGenerator;
   protected GUI gui;
   protected Serializer serializer;
    private  ApplicationFramework(){

    }
    public void initialize(GUI gui,DraftRoomRepository draftRoomRepository,Serializer serializer){
        this.gui = gui;
        messageGenerator = new MessageGenerator();
        this.serializer = serializer;
        Logger consoleLogger = LoggerFactory.createLogger("CONSOLE");
        Logger fileLogger = LoggerFactory.createLogger("FILE");
        messageGenerator.registerSubscriber(consoleLogger);
        messageGenerator.registerSubscriber(fileLogger);
        this.draftRoomRepository = draftRoomRepository;
        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.setVisible(true);


    }
public void run(){
        gui.start();
}
    public static ApplicationFramework getInstance() {
        if(instance == null) instance = new ApplicationFramework();
        return instance;
    }
}

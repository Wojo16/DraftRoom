package raf.draft.dsw.gui.swing;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.actions.ActionManager;
import raf.draft.dsw.controller.messagegenerator.MessageGenerator;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.messages.Message;

import javax.swing.*;
import java.awt.*;

@Setter
@Getter
public class MainFrame extends JFrame implements ISubscriber {
    //buduca polja za sve komponente view-a na glavnom prozoru
    private static MainFrame instance;
    private ActionManager actionManager = new ActionManager();
    private MainFrame(ActionManager actionManager){
        initialize();
    }

    private void initialize(){

        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setSize(screenWidth / 2, screenHeight / 2);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("DraftRoom");

        MyMenuBar menu = new MyMenuBar(actionManager);
        setJMenuBar(menu);

        MyToolBar toolBar = new MyToolBar(actionManager);
        add(toolBar, BorderLayout.NORTH);
    }

    public static MainFrame getInstance() {
        if (instance == null) {
            instance = new MainFrame(new ActionManager());
        }
        return instance;
    }

    @Override
    public void update(Message message) {
        showMessageDalog(message);
    }

    private void showMessageDalog(Message message) {
        JOptionPane.showMessageDialog(this, message.toString(), message.getMessageType(), JOptionPane.ERROR_MESSAGE);
    }
}

package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.actions.ActionManager;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.DraftTreeImplementation;
import raf.draft.dsw.model.messages.Message;

import javax.swing.*;
import java.awt.*;

@Setter
@Getter
public class MainFrame extends JFrame implements ISubscriber {
    //buduca polja za sve komponente view-a na glavnom prozoru

    private MyMenuBar menu;
    private static MainFrame instance;
    private ActionManager actionManager ;
    private DraftTree draftTree;
    private JTabbedPane tabbedPane ;
    private MainFrame(ActionManager actionManager){
        initialize();
        this.actionManager = actionManager;
    }

    private void initialize(){
        actionManager = new ActionManager();
        draftTree = new DraftTreeImplementation();

        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setSize(screenWidth / 2, screenHeight / 2);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("DraftRoom");

        menu = new MyMenuBar(actionManager);
        setJMenuBar(menu);

        MyToolBar toolBar = new MyToolBar(actionManager);
        add(toolBar, BorderLayout.NORTH);


        JTree projectExplorer = draftTree.generateTree(ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer());
        JPanel desktop =new JPanel();
        JScrollPane scroll=new JScrollPane(projectExplorer);
        scroll.setMinimumSize(new Dimension(200,150));
        JSplitPane split=new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,scroll,desktop);
        getContentPane().add(split,BorderLayout.CENTER);
        split.setDividerLocation(250);
        split.setOneTouchExpandable(true);

        tabbedPane = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.WRAP_TAB_LAYOUT);
        desktop.add(tabbedPane, BorderLayout.CENTER);
        tabbedPane.setTabPlacement(JTabbedPane.TOP);
        tabbedPane.addTab("Listing", new JPanel());
        tabbedPane.addTab("Comment", new JTextArea(10, 40));
        tabbedPane.addTab("Register", new JPanel());
        tabbedPane.addTab("Contact Us", new JPanel());
        tabbedPane.addTab("More..", new JPanel());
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

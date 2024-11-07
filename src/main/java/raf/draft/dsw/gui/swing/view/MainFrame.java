package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.actions.ActionManager;
import raf.draft.dsw.controller.messagegenerator.ConsoleLogger;
import raf.draft.dsw.controller.messagegenerator.MessageGenerator;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.DraftTreeImplementation;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.tree.treeobserver.TabPublisher;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

@Setter
@Getter
public class MainFrame extends JFrame implements ISubscriber {
    //buduca polja za sve komponente view-a na glavnom prozoru

    private MyMenuBar menu;
    private static MainFrame instance;
    private ActionManager actionManager ;
    private DraftTree draftTree;
    private JTabbedPane tabbedPane ;
    private MessageGenerator messageGenerator;
    private TabPublisher tabPublisher;
    private ProjectView projectView;
    private Toolkit kit;
    private MyToolBar toolBar;
    private JTree projectExplorer ;
    private JPanel desktop;
    private MainFrame(ActionManager actionManager){
        initialize();
        additems();
        this.actionManager = actionManager;
    }

    private void additems() {
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setSize((int)(screenWidth / 1.3), (int)(screenHeight / 1.3));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("DraftRoom");

        setJMenuBar(menu);
        add(toolBar, BorderLayout.NORTH);
        projectExplorer = draftTree.generateTree(ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer());

        JScrollPane scroll=new JScrollPane(projectExplorer);
        scroll.setMinimumSize(new Dimension(200,150));
        JSplitPane split=new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,scroll,desktop);
        getContentPane().add(split,BorderLayout.CENTER);
        split.setDividerLocation(250);
        split.setOneTouchExpandable(true);

        tabbedPane = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.WRAP_TAB_LAYOUT);
        desktop.add(tabbedPane, BorderLayout.CENTER);
        tabbedPane.setTabPlacement(JTabbedPane.TOP);
        getContentPane().add(projectView,BorderLayout.EAST);



        projectExplorer.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();
                    if(selected.getDraftNode() instanceof Room){
                        MainFrame.getInstance().getTabbedPane().addTab((selected.getDraftNode().getIme()),((Room) selected.getDraftNode()).getPanelRoom());

                    }
                }

            }
        });
    }

    private void initialize(){
        actionManager = new ActionManager();
        draftTree = new DraftTreeImplementation();
        messageGenerator = new MessageGenerator();
        tabPublisher = new TabPublisher();
        kit = Toolkit.getDefaultToolkit();
        menu = new MyMenuBar(actionManager);
        toolBar = new MyToolBar(actionManager);
        add(toolBar, BorderLayout.NORTH);
        projectView = new ProjectView();
        desktop =new JPanel();
    }

    public static MainFrame getInstance() {
        if (instance == null) {
            instance = new MainFrame(new ActionManager());
        }
        return instance;
    }

    @Override
    public void update(Message message) {
        System.out.println("doslo je dovde");
            JOptionPane optionPane = new JOptionPane(message.getSadrzaj()+ message.getTimestamp());
            JDialog dialog = optionPane.createDialog(null, message.getMessageType());
            dialog.setVisible(true);

    }

    private void showMessageDalog(Message message) {
        JOptionPane.showMessageDialog(this, message.toString(), message.getMessageType(), JOptionPane.ERROR_MESSAGE);
    }
}

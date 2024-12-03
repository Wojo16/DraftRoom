package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.actions.ActionManager;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.DraftTreeImplementation;
import raf.draft.dsw.model.TabPaneModel;

import javax.swing.*;
import java.awt.*;

@Setter
@Getter
public class MainFrame extends JFrame implements ISubscriber {
    private MyMenuBar menu;
    private static MainFrame instance;
    private ActionManager actionManager ;
    private DraftTree draftTree;
    private ProjectView projectView;
    private Toolkit kit;
    private MyToolBar toolBar;
    private JTree projectExplorer ;
    private JPanel desktop;
    private TabPaneModel tabPaneModel;
    private TabPane tabPane;
    private RoomView roomView;
    private RoomToolBar roomToolBar;
    private MainFrame(){
    }

    private void additems() {
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height*3/4;
        int screenWidth = (int) (screenSize.width*3/4);
        setSize(screenWidth,screenHeight);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("DraftRoom");

        setJMenuBar(menu);
        add(toolBar, BorderLayout.NORTH);
        projectExplorer = draftTree.generateTree(ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer());

        JScrollPane scroll=new JScrollPane(projectExplorer);
        JSplitPane split=new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,scroll,desktop);
        getContentPane().add(split,BorderLayout.CENTER);
        split.setDividerLocation(250);
        split.setOneTouchExpandable(true);

        tabPane.setPreferredSize(new Dimension(screenWidth-350, screenHeight-180));
        desktop.add(tabPane, BorderLayout.CENTER);
        JPanel sidePanels = new JPanel();
        sidePanels.setLayout(new BoxLayout(sidePanels, BoxLayout.Y_AXIS));
        sidePanels.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidePanels.add(projectView);
        desktop.add(roomToolBar, BorderLayout.WEST);
        desktop.add(sidePanels,BorderLayout.EAST);
    }

    private void initialize(){actionManager = new ActionManager();

        tabPaneModel = new TabPaneModel();
        tabPane = new TabPane(tabPaneModel);
        draftTree = new DraftTreeImplementation();
        kit = Toolkit.getDefaultToolkit();
        menu = new MyMenuBar(actionManager);
        toolBar = new MyToolBar(actionManager);
        roomToolBar = new RoomToolBar(actionManager);
        add(toolBar, BorderLayout.NORTH);
        projectView = new ProjectView();
        desktop =new JPanel(new BorderLayout());
        ApplicationFramework.getInstance().getMessageGenerator().registerSubscriber(this);

    }

    public static MainFrame getInstance() {
        if (instance == null) {
            instance = new MainFrame();
            instance.initialize();
            instance.additems();
        }
        return instance;
    }


    @Override
    public void update(Object value) {
        JOptionPane.showMessageDialog(this, value.toString(),"GRESKA", JOptionPane.ERROR_MESSAGE);
    }
}

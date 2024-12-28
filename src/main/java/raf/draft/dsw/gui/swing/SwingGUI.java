package raf.draft.dsw.gui.swing;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.commands.CommandManager;
import raf.draft.dsw.core.GUI;
import raf.draft.dsw.gui.swing.view.MainFrame;
@Getter
@Setter
public class SwingGUI implements GUI {
    private MainFrame mainFrameInstance;
    private CommandManager commandManager;
    public SwingGUI() {

    }
    @Override
    public void start() {
        mainFrameInstance = MainFrame.getInstance();
        commandManager = new CommandManager();
        disableRedoAction();
        disableUndoAction();
        mainFrameInstance.setVisible(true);
    }

    @Override
    public CommandManager getCommandManager() {
        return this.commandManager;
    }

    @Override
    public void disableUndoAction() {
        MainFrame.getInstance().getActionManager().getUndoAction().setEnabled(false);

    }




    @Override
    public void disableRedoAction() {
        MainFrame.getInstance().getActionManager().getDoAction().setEnabled(false);

    }
    @Override
    public void enableRedoAction() {
        MainFrame.getInstance().getActionManager().getDoAction().setEnabled(true);


    }
    @Override
    public void enableUndoAction() {
        MainFrame.getInstance().getActionManager().getUndoAction().setEnabled(true);

    }

}

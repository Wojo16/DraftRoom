
package raf.draft.dsw.core;


import raf.draft.dsw.controller.commands.CommandManager;

public interface GUI {
    void start();
    CommandManager getCommandManager();
    void enableUndoAction();
    void disableUndoAction();
    void enableRedoAction();
    void disableRedoAction();
}
package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.controller.state.StateManager;
import raf.draft.dsw.model.events.EventModel;
import raf.draft.dsw.model.events.EventType;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

@Getter
@Setter
public class ProjectView extends JPanel implements ISubscriber {
    private Project project;
    private JLabel labelProject;
    private JLabel labelProjectAuthor;
    private StateManager stateManager;
    public ProjectView() {
        initialize();
        initializeGUI();
    }
    private void initialize() {
        updateProject(MainFrame.getInstance().getTabPaneModel().getProject());
        MainFrame.getInstance().getTabPaneModel().registerSubscriber(this);
    }
    private void initializeGUI(){
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setAlignmentX(LEFT_ALIGNMENT);
        this.labelProject = new JLabel();
        this.labelProjectAuthor = new JLabel();
        updateProjectLabel();
        updateProjectAuthorLabel();
        add(labelProject);
        add(labelProjectAuthor);
    }
    private void updateProjectLabel(){
        String projectName = project != null ? project.getIme() : "/";
        labelProject.setText("Project: " + projectName);
    }

    private void updateProjectAuthorLabel(){
        String projectAuthor = project != null ? project.getAutor(): "/";
        labelProjectAuthor.setText("Author: " + projectAuthor);
    }
    private void updateProject(Project newProject){
        if(this.project != null)
            this.project.removeSubscriber(this);
        this.project = newProject;
        if(this.project != null)
            this.project.registerSubscriber(this);
    }
    public void refresh(){
        updateProjectLabel();
        updateProjectAuthorLabel();
    }
    @Override
    public void update(Object value) {
        if(value instanceof EventModel event) {
            if (event.getType() == EventType.PROJECT_SET) {
                if (event.getValue() instanceof Project newProject)
                    updateProject(newProject);
                else if(event.getValue() == null)
                    updateProject(null);
                refresh();
            }
            else if(event.getType() == EventType.PROJECT_NAME)
                updateProjectLabel();
            else if (event.getType() == EventType.PROJECT_AUTHOR)
                updateProjectAuthorLabel();
        }
    }
    public void startState(String name){
        switch(name){
            case "Bed":
             //stateManager.setAddState();
        }
    }
}

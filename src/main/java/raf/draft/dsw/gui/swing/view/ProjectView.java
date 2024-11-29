package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.ISubscriber;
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
    JLabel lProjekat;
    JLabel lBuilding;
    JLabel lAutor;
    JLabel lSelectovaniCvor;
    JLabel lPutanja;
    Project selectedProject;
    public ProjectView() {
        initialize();
        addelements();

    }
    private void initialize(){
        lProjekat= new JLabel("Trenutni Projekat: ");
        lBuilding = new JLabel("Trenutni Building: /");
        lAutor= new JLabel("Autor: ");
        lPutanja = new JLabel("Putanja: " );
        lSelectovaniCvor = new JLabel("Selectovani Cvor: ");

    }
    private void addelements() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.add(lProjekat);
        this.add(lBuilding);
        this.add(lAutor);
        this.add(lPutanja);
        this.add(lSelectovaniCvor);
        this.setBorder(new EmptyBorder(5,10,0,10));
    }

    public void updateProject(Project newProject){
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

    private void updateProjectLabel(){
        String projectName = project != null ? project.getIme() : "/";
        lProjekat.setText("Project: " + projectName);
    }

    private void updateProjectAuthorLabel(){
        String projectAuthor = project != null ? project.getAutor() : "/";
        lAutor.setText("Author: " + projectAuthor);
    }


    @Override
    public void update(String message, DraftNode draftNode) {

    }

    @Override
    public void update(Message message) {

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
}

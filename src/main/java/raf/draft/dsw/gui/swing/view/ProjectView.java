package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.tree.treeobserver.TreeObserver;
import raf.draft.dsw.gui.swing.tree.treeobserver.TreePublisher;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
@Getter
@Setter
public class ProjectView extends JPanel implements TreeObserver {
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

    @Override
    public void update(String message,DraftNode draftNode) {
         Project selectedPromena = selectedProject;
            if(draftNode instanceof Room){
            if(draftNode.getParent() instanceof Building){
                lBuilding.setText("Trenutni building: "+draftNode.getParent().getIme());
                lProjekat.setText("Trenutni projekat "+draftNode.getParent().getParent().getIme());
                selectedProject = (Project) draftNode.getParent().getParent();
                lAutor.setText("Autor: "+((Project)draftNode.getParent().getParent()).getAutor());
                lSelectovaniCvor.setText("Selectovani cvor: "+ draftNode.getIme());
                lPutanja.setText("Putanja: "+ ((Project) draftNode.getParent().getParent()).getPutanja());
            }else{
                lBuilding.setText("Trenutni building: /");
                lProjekat.setText("Trenutni projekat: "+draftNode.getParent().getIme());
                selectedProject = (Project) draftNode.getParent();
                lAutor.setText("Autor:"+((Project)draftNode.getParent()).getAutor());
                lSelectovaniCvor.setText("Selectovani cvor: "+ draftNode.getIme());
                lPutanja.setText("Putanja: "+ ((Project) draftNode.getParent()).getPutanja());
            }
            } else if (draftNode instanceof Project) {
                lBuilding.setText("Trenutni building: /");
                lProjekat.setText("Trenutni projekat "+draftNode.getIme());
                selectedProject = (Project) draftNode;
                lAutor.setText("Autor: "+((Project)draftNode).getAutor());
                lSelectovaniCvor.setText("Selectovani cvor: "+ draftNode.getIme());
                lPutanja.setText("Putanja:" + ((Project) draftNode).getPutanja());

            } else if (draftNode instanceof Building) {
                lBuilding.setText("Trenutni building: "+draftNode.getIme());
                selectedProject = (Project) draftNode.getParent();
                lProjekat.setText("Trenutni projekat: "+draftNode.getParent().getIme());
                lAutor.setText("Autor: "+((Project)draftNode.getParent()).getAutor());
                lSelectovaniCvor.setText("Selectovani cvor: "+ draftNode.getIme());
                lPutanja.setText("Putanja: "+ ((Project) draftNode.getParent()).getPutanja());

            }
            if(!selectedProject.equals(selectedPromena)){
                MainFrame.getInstance().getTabbedPane().removeAll();

            }

    }
}

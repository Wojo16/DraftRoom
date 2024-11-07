package raf.draft.dsw.gui.swing.view;

import javax.swing.*;
import java.awt.*;

public class ProjectView extends JPanel {
    JLabel lProjekat;
    JLabel lBuilding;
    JLabel lAutor;
    public ProjectView() {
        initialize();
        addelements();

    }
    private void initialize(){
        lProjekat= new JLabel("Trenutni Projekat: ");
        lBuilding = new JLabel("Trenutni Building: /");
        lAutor= new JLabel("Autor: ");

    }
    private void addelements() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.add(lProjekat);
        this.add(lBuilding);
        this.add(lAutor);
    }
}

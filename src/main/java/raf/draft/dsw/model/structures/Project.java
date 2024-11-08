package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import org.w3c.dom.Node;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.treeobserver.TreeObserver;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.List;
@Getter
@Setter
public class Project extends DraftNodeComposite implements TreeObserver {
    private String ime;
    private String autor;
    private String putanja;

    public Project(String ime, DraftNode parent) {
        super(ime, parent);
        this.ime = ime;
        this.autor = "/";
        ApplicationFramework.getInstance().getTabPublisher().addObserver(this);
    }

    public Project(String ime, DraftNode parent, List<DraftNode> children) {
        super(ime, parent, children);
    }



    @Override
    public void addChild(DraftNode child) {
        if (child instanceof Building){
            Building building = (Building) child;
            if (!this.getChildren().contains(building)){
                this.getChildren().add(building);
            }
        }else if(child instanceof Room){
            Room room = (Room) child;
            if (!this.getChildren().contains(room)){
                this.getChildren().add(room);
            }
        }
    }

    @Override
    public void removeChild(DraftNode child) {
        super.removeChild(child);
    }

    @Override
    public void display() {
        super.display();
    }

    @Override
    public void update(String message,DraftNode draftNode) {
        if(this.equals(draftNode)){
            System.out.println("Tab '" + this.getIme() + "' selektovan: " + message);
            if (message.equals("Node deleted")) {

            } else if (message.equals("Selected Node")){

            };
        }
    }
}

package raf.draft.dsw.model.nodes;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.roomelements.*;

@Getter
@Setter
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXTERNAL_PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Room.class, name = "Room"),
        @JsonSubTypes.Type(value = Building.class, name = "Building"),
        @JsonSubTypes.Type(value = Project.class, name = "Project"),
        @JsonSubTypes.Type(value = Bath.class, name = "Bath"),
        @JsonSubTypes.Type(value = Bed.class, name = "Bed"),
        @JsonSubTypes.Type(value = Boiler.class, name = "Boiler"),
        @JsonSubTypes.Type(value = Door.class, name = "Door"),
        @JsonSubTypes.Type(value = Sink.class, name = "Sink"),
        @JsonSubTypes.Type(value = Table.class, name = "Table"),
        @JsonSubTypes.Type(value = Toilet.class, name = "Toilet"),
        @JsonSubTypes.Type(value = Wardrobe.class, name = "Wardrobe"),
        @JsonSubTypes.Type(value = WashingMachine.class, name = "WashingMachine")
})

public abstract class DraftNode {
    private String ime;
    @JsonIgnore
    private DraftNode parent;

    public DraftNode(String ime) {
        this.ime = ime;
    }

    public abstract void addChild(DraftNode child);

    public abstract void removeChild(DraftNode child);

    public DraftNode(String ime, DraftNode parent) {
        this.ime = ime;
        this.parent = parent;
    }

    public Project findParentProject() {
        return findProjectRecursive(this);
    }

    private Project findProjectRecursive(DraftNode node) {
        if (node == null || node instanceof Project)
            return (Project) node;
        return findProjectRecursive(node.getParent());
    }
}


package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;
import org.w3c.dom.Node;
import raf.draft.dsw.model.structures.Room;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
public abstract class DraftNodeComposite extends DraftNode{
  List<DraftNode> children;

 public DraftNodeComposite(String ime, DraftNode parent) {
  super(ime,parent);
  this.children = new ArrayList<>();
 }

 public DraftNodeComposite(String ime, DraftNode parent, List<DraftNode> children) {
  super(ime, parent);
  this.children = children;
 }

 public void addChild(DraftNode child) {
  children.add(child);
 }

 public void removeChild(DraftNode child) {
  children.remove(child);
 }
 public List<DraftNode> getChildren() {
  return children;
 }
 public void setChildren(List<DraftNode> children) {
  this.children = new ArrayList<>();
  for (DraftNode child : children){
   this.children.add(child);
   child.setParent(this);


  }
 }
}

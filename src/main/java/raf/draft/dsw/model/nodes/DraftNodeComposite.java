package raf.draft.dsw.model.nodes;

import org.w3c.dom.Node;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public abstract class DraftNodeComposite extends DraftNode{
 private List<DraftNode> children = new ArrayList<>();

 public DraftNodeComposite(String ime, List<DraftNode> children) {
  super(ime);
  this.children = children;
 }
 public void addChild(DraftNode child) {
  children.add(child);

 }
 public void removeChild(DraftNode child) {
  children.remove(child);
 }

 @Override
 public void display() {
  for(DraftNode node: children){
   node.display();
  }
 }
}

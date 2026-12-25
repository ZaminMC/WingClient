package net.optifine.render;

import mc.*;
import net.optifine.util.LinkedList;

public class VboRange {
   public int position = -1;
   public int size = 0;
   private VboRange prev = null;
   private VboRange next = null;
   private LinkedList.Node<VboRange> node = null;

   public VboRange() {
   }

   public int getPosition() {
      return this.position;
   }

   public void setPosition(int var1) {
      this.position = var1;
   }

   public int getSize() {
      return this.size;
   }

   public void setSize(int var1) {
      this.size = var1;
   }

   public int getPositionNext() {
      return this.position + this.size;
   }

   public VboRange getPrev() {
      return this.prev;
   }

   public void setPrev(VboRange var1) {
      this.prev = var1;
   }

   public VboRange getNext() {
      return this.next;
   }

   public void setNext(VboRange var1) {
      this.next = var1;
   }

   public LinkedList.Node<VboRange> getNode() {
      return this.node;
   }

   public void setNode(LinkedList.Node<VboRange> var1) {
      this.node = var1;
   }
}

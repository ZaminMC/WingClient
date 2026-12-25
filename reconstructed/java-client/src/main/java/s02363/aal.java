package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class aal implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final aak aSX;
   aal(aak var1) {
      this.aSX = var1;
   }

   public void g(MutableBoolean var1) {
      aak.access$000(this.aSX).setValue(var1.getValue());
   }
}

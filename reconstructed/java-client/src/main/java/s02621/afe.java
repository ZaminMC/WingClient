package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class afe implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final afa baX;
   afe(afa var1) {
      this.baX = var1;
   }

   public void g(MutableBoolean var1) {
      db.jn.clearCache();
   }
}

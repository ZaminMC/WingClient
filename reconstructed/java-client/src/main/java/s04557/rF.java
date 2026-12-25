package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class rF implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final rE Mv;
   rF(rE var1) {
      this.Mv = var1;
   }

   public void g(MutableBoolean var1) {
      db.jn.clearCache();
   }
}

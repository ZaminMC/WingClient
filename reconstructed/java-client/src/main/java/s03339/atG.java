package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class atG implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final atE cfo;
   atG(atE var1) {
      this.cfo = var1;
   }

   public void g(MutableBoolean var1) {
      this.cfo.bgA();

      for (atO var3 : (Iterable<atO>) atE.a(this.cfo)) {
         var3.resetCache();
      }
   }
}

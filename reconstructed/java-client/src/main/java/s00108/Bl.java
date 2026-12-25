package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class Bl implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final Bk ZI;
   Bl(Bk var1) {
      this.ZI = var1;
   }

   public void g(MutableBoolean var1) {
      Bm var2 = new Bm(this);
      aCX var3 = db.getInstance().eY();
      if (var1.booleanValue()) {
         var3.b(this.ZI.Cf, var2);
      } else {
         var3.a(this.ZI.Cf, var2);
      }
   }
}

package net.badlion.a;
import mc.*;
import mc.avb;


class aQd implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final aQc cWW;
   private final WD cWV;
   aQd(aQc var1, WD var2) {
      this.cWW = var1;
      this.cWV = var2;
   }

   public void f(Boolean var1) {
      if (var1) {
         this.cWV.ahZ();
         avb.b();
      }
   }
}

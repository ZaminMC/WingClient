package net.badlion.a;
import mc.*;
import mc.avb;
import mc.ave;
import mc.avh;


class aQe implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final aQc cWW;
   private final avb cWX;
   aQe(aQc var1, avb var2) {
      this.cWW = var1;
      this.cWX = var2;
   }

   public void f(Boolean var1) {
      if (var1) {
         ave.A().t.a(this.cWX, this.cWX.h());
         avb.b();
      }
   }
}

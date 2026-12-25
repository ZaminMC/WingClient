package net.badlion.a;
import mc.*;
import mc.avb;
import mc.ave;
import mc.avh;


class aQf implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final aQc cWW;
   aQf(aQc var1) {
      this.cWW = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         db.jI.md();

         for (avb var5 : ave.A().t.ax) {
            var5.b(var5.h());
         }

         avb.b();
      }
   }
}

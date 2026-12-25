package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class aur implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final auq chL;
   aur(auq var1) {
      this.chL = var1;
   }

   public void g(MutableBoolean var1) {
      if (auq.a(this.chL).getValue()) {
         a var2 = db.getInstance().getModProfileManager().aon();
         if (var1.getValue()) {
            var2.a(auq.b(this.chL));
         } else {
            var2.b(auq.b(this.chL));
         }
      }
   }
}

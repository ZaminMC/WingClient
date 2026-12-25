package net.badlion.a;
import mc.*;


class sR implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final sA NK;
   sR(sA var1) {
      this.NK = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         agV.aF();
         db.getInstance().fC().ayj().a(agf.bdz.aAu());
      }

      db.minecraft.k(null);
   }
}

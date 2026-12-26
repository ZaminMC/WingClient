package net.badlion.a;
import mc.*;


class mO implements net.badlion.clientcommon.util.cx<Boolean> {





   private final mN FZ;
   mO(mN var1) {
      this.FZ = var1;
   }

   public void update(Boolean var1) {
      if (var1) {
         mF.a(this.FZ.FX).bid().remove(this.FZ.FY);
         this.FZ.FX.rR();
      }
   }
}

package net.badlion.a;
import mc.*;


class Bo implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final Bk ZI;
   Bo(Bk var1) {
      this.ZI = var1;
   }

   public Boolean oX() {
      return this.ZI.ZF.pX() != null && this.ZI.ZF.pX().equals(this.ZI.Cf);
   }
}

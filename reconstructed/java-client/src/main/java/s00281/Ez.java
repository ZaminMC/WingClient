package net.badlion.a;
import mc.*;


class Ez implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final Ew adK;
   private final aHj adH;
   Ez(Ew var1, aHj var2) {
      this.adK = var1;
      this.adH = var2;
   }

   public Boolean oX() {
      return this.adK.GQ == this.adH;
   }
}

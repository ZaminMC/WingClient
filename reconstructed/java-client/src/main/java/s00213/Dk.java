package net.badlion.a;
import mc.*;


class Dk implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final Dj acA;
   private final Object YG;
   Dk(Dj var1, Object var2) {
      this.acA = var1;
      this.YG = var2;
   }

   public Boolean oX() {
      return this.YG == this.acA.getSelectedValue();
   }
}

package net.badlion.a;
import mc.*;


class ih implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final hX AL;
   ih(hX var1) {
      this.AL = var1;
   }

   public Boolean oX() {
      return this.AL.pk() == db.getInstance().fI().zX().cD("Dark");
   }
}

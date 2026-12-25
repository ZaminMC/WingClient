package net.badlion.a;
import mc.*;


class xS implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final xO So;
   xS(xO var1) {
      this.So = var1;
   }

   public Boolean oX() {
      return this.So.zs() == db.getInstance().fI().zX().cD("Dark");
   }
}

package net.badlion.a;
import mc.*;


class rv implements net.badlion.clientcommon.util.co<Boolean> {
   public Boolean get() {
      return this.oX();
   }

   private final rq Mm;
   private final YK Mn;
   rv(rq var1, YK var2) {
      this.Mm = var1;
      this.Mn = var2;
   }

   public Boolean oX() {
      return rq.c(this.Mm).contains(this.Mn.getInternalName());
   }
}

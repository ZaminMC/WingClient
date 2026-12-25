package net.badlion.a;
import mc.*;


final class Sx implements Ui<Boolean> {
   public void onChange(Boolean var1) {
      this.q(var1);
   }
   public void onChange(Object var1) {
      this.q((Boolean)var1);
   }

   public void q(Boolean var1) {
      db.getInstance().fK().k("ofDynamicFov", var1);
   }
}

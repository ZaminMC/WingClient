package net.badlion.a;
import mc.*;


class yj implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final yf SU;
   yj(yf var1) {
      this.SU = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         db.minecraft.dI("https://www.badlion.net/account/codes");
      }
   }
}

package net.badlion.a;
import mc.*;


class ji implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final jh BE;
   ji(jh var1) {
      this.BE = var1;
   }

   public void f(Boolean var1) {
      yM var2 = db.getInstance().fI().r(jn.class);
      if (var2 != null) {
         ((jn)var2).pV();
      }
   }
}

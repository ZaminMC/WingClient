package net.badlion.a;
import mc.*;


class jO implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final jN Cc;
   jO(jN var1) {
      this.Cc = var1;
   }

   public void f(Boolean var1) {
      yM var2 = db.getInstance().fI().r(jS.class);
      if (var2 != null) {
         ((jS)var2).pV();
      }
   }
}

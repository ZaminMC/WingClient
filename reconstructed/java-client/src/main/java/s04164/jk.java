package net.badlion.a;
import mc.*;


class jk implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final je BD;
   private final aDu BF;
   private final aDt BG;
   jk(je var1, aDu var2, aDt var3) {
      this.BD = var1;
      this.BF = var2;
      this.BG = var3;
   }

   public void f(Boolean var1) {
      if (var1) {
         this.BF.b(this.BG);
         this.BF.buM().remove(this.BG);
         yM var2 = db.getInstance().fI().j((Class<? extends yM>)this.BD.getClass());
         if (var2 != null) {
            var2.focus();
         }
      }
   }
}

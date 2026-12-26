package net.badlion.a;
import mc.*;


class jj implements net.badlion.clientcommon.util.cx<String> {





   private final je BD;
   private final aDu BF;
   private final aDt BG;
   jj(je var1, aDu var2, aDt var3) {
      this.BD = var1;
      this.BF = var2;
      this.BG = var3;
   }

   public void update(String var1) {
      if (!var1.isEmpty()) {
         this.BF.b(new aDt(this.BG.getName()));
         this.BG.setName(this.BD.az(var1));
         this.BF.a(this.BG);
      }

      yM var2 = db.getInstance().fI().j((Class<? extends yM>)this.BD.getClass());
      if (var2 != null) {
         var2.focus();
      }
   }
}

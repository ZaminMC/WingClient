package net.badlion.a;
import mc.*;


class FJ implements net.badlion.clientcommon.util.cx<String> {





   private final FH agG;
   private final Iv agF;
   FJ(FH var1, Iv var2) {
      this.agG = var1;
      this.agF = var2;
   }

   public void update(String var1) {
      if (!var1.isEmpty()) {
         try {
            float var2 = Float.parseFloat(var1);
            this.agF.aO(var2);
            this.agF.Go().slide((Iq<?>)this.agF, var2);
         } catch (Exception var3) {
         }

         if (this.agF.Gv() != null) {
            this.agF.Gv().ck(this.agG.a(this.agF));
         }
      }
   }
}

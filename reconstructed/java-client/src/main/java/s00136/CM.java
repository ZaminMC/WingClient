package net.badlion.a;
import mc.*;


class CM implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final CL abB;
   CM(CL var1) {
      this.abB = var1;
   }

   public void av(String var1) {
      if (CL.a(this.abB) != null) {
         if (CL.b(this.abB) != null) {
            CL.b(this.abB).dN(var1);
         }

         float var2 = CL.a(this.abB).getWidth();
         this.abB.bm(true);
         if (var2 < CL.a(this.abB).getWidth()) {
            gL var3 = CL.c(this.abB).Bj().By();
            var3.y(var3.nI() - var3.nH());
         }
      }
   }
}

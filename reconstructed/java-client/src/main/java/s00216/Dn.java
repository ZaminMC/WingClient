package net.badlion.a;
import mc.*;


class Dn implements net.badlion.clientcommon.util.cx<IR> {
   public void update(IR var1) {
      this.d(var1);
   }
   public void update(Object var1) {
      this.d((IR)var1);
   }

   private final Dm acE;
   private final boolean acD;
   Dn(Dm var1, boolean var2) {
      this.acE = var1;
      this.acD = var2;
   }

   public void d(IR var1) {
      if (this.acD) {
         this.acE.h(var1);
      }
   }
}

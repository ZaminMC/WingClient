package net.badlion.a;
import mc.*;


import java.util.List;

class uS implements net.badlion.clientcommon.util.cx<List<aIM>> {
   public void update(List var1) {
      this.l(var1);
   }
   public void update(Object var1) {
      this.l((List)var1);
   }

   private final uM Py;
   private final List Pz;
   private final aID PA;
   private final int PB;
   uS(uM var1, List var2, aID var3, int var4) {
      this.Py = var1;
      this.Pz = var2;
      this.PA = var3;
      this.PB = var4;
   }

   public void l(List<aIM> var1) {
      if (var1 != null) {
         this.Pz.addAll(var1);
         if (this.PA.page < this.PB && var1.size() >= 9) {
            this.PA.page++;
            uM.a(this.Py, this.PA, this.PB, this.Pz);
         } else {
            uM.a(this.Py, this.Pz);
         }
      } else {
         uM.a(this.Py, this.Pz);
      }
   }
}

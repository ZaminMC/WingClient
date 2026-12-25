package net.badlion.a;
import mc.*;


class FM implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final FH agG;
   private final Aq agH;
   private final zu agI;
   FM(FH var1, Aq var2, zu var3) {
      this.agG = var1;
      this.agH = var2;
      this.agI = var3;
   }

   public void f(Boolean var1) {
      if (this.agH != null) {
         this.agH.onClick();
      } else {
         if (this.agI instanceof Aw) {
            ((Aw)this.agI).onClick();
         } else if (this.agI instanceof IB) {
            ((IB)this.agI).GA();
         } else if (this.agI instanceof AY) {
            ((AY)this.agI).bI(false);
         }
      }
   }
}

package net.badlion.a;
import mc.*;


class aam implements net.badlion.clientcommon.util.cx<aHf> {
   public void update(aHf var1) {
      this.c(var1);
   }
   public void update(Object var1) {
      this.c((aHf)var1);
   }

   private final aak aSX;
   aam(aak var1) {
      this.aSX = var1;
   }

   public void c(aHf var1) {
      if (var1 instanceof aeK) {
         this.aSX.deleteSetting((aeK)var1);
      }
   }
}

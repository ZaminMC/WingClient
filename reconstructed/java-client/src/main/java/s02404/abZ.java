package net.badlion.a;
import mc.*;


class abZ implements net.badlion.clientcommon.util.cx<Integer> {
   public void update(Integer var1) {
      this.b(var1);
   }
   public void update(Object var1) {
      this.b((Integer)var1);
   }

   private final abW aVU;
   abZ(abW var1) {
      this.aVU = var1;
   }

   public void b(Integer var1) {
      abW.a(this.aVU, var1);
   }
}

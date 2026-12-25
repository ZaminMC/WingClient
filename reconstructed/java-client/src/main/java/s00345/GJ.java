package net.badlion.a;
import mc.*;


class GJ implements net.badlion.clientcommon.util.cx<Integer> {
   public void update(Integer var1) {
      this.b(var1);
   }
   public void update(Object var1) {
      this.b((Integer)var1);
   }

   private final GE aiv;
   GJ(GE var1) {
      this.aiv = var1;
   }

   public void b(Integer var1) {
      this.aiv.bq(var1);
   }
}

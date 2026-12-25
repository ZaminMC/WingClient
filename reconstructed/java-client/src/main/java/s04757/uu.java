package net.badlion.a;
import mc.*;


class uu implements net.badlion.clientcommon.util.cx<Integer> {
   public void update(Integer var1) {
      this.b(var1);
   }
   public void update(Object var1) {
      this.b((Integer)var1);
   }

   private final un Pl;
   uu(un var1) {
      this.Pl = var1;
   }

   public void b(Integer var1) {
      this.Pl.update();
   }
}

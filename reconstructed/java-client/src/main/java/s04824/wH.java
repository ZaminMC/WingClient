package net.badlion.a;
import mc.*;


class wH implements net.badlion.clientcommon.util.cx<wF> {
   public void update(wF var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((wF)var1);
   }

   private final wG Rx;
   wH(wG var1) {
      this.Rx = var1;
   }

   public void g(wF var1) {
      this.Rx.b(var1);
   }
}

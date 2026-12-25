package net.badlion.a;
import mc.*;


class rI implements net.badlion.clientcommon.util.cx<gc> {
   public void update(gc var1) {
      this.b(var1);
   }
   public void update(Object var1) {
      this.b((gc)var1);
   }

   private final rE Mv;
   private final eh Mw;
   rI(rE var1, eh var2) {
      this.Mv = var1;
      this.Mw = var2;
   }

   public void b(gc var1) {
      this.Mw.jO().setValue(var1);
   }
}

package net.badlion.a;
import mc.*;


class hi implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   private final hh Ai;
   hi(hh var1) {
      this.Ai = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         this.Ai.Ah.mr().reset();
      }
   }
}

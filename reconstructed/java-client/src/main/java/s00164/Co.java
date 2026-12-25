package net.badlion.a;
import mc.*;


class Co implements net.badlion.clientcommon.util.cx<Integer> {
   public void update(Integer var1) {
      this.b(var1);
   }
   public void update(Object var1) {
      this.b((Integer)var1);
   }

   private final Ck aax;
   Co(Ck var1) {
      this.aax = var1;
   }

   public void b(Integer var1) {
      if (Ck.d(this.aax) != null) {
         Ck.d(this.aax).update(this.aax.aN(var1));
      }
   }
}

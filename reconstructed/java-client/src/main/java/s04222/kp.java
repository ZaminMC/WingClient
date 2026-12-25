package net.badlion.a;
import mc.*;


class kp implements net.badlion.clientcommon.util.cx<Integer> {
   public void update(Integer var1) {
      this.b(var1);
   }
   public void update(Object var1) {
      this.b((Integer)var1);
   }

   private final kj CK;
   kp(kj var1) {
      this.CK = var1;
   }

   public void b(Integer var1) {
      String var2 = kj.b(this.CK).U(var1);
      kj.a(this.CK, var1);
      kj.a(this.CK, var2);
   }
}

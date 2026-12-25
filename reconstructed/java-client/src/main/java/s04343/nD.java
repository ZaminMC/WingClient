package net.badlion.a;
import mc.*;


class nD implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final nB Hi;
   nD(nB var1) {
      this.Hi = var1;
   }

   public void av(String var1) {
      if (!var1.isEmpty() && (nB.a(this.Hi) == null || !nB.a(this.Hi).equalsIgnoreCase(var1))) {
         nB.a(this.Hi, var1);
      }
   }
}

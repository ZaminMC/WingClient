package net.badlion.a;
import mc.*;


class qb implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final qa Ld;
   qb(qa var1) {
      this.Ld = var1;
   }

   public void av(String var1) {
      pY.a(this.Ld.Lc, var1, null);
   }
}

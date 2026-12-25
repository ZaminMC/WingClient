package net.badlion.a;
import mc.*;


class kD implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final kB Dc;
   kD(kB var1) {
      this.Dc = var1;
   }

   public void av(String var1) {
      kB.a(this.Dc, var1);
      kB.a(this.Dc, 20L);
   }
}

package net.badlion.a;
import mc.*;


class mV implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final mR Gd;
   mV(mR var1) {
      this.Gd = var1;
   }

   public void av(String var1) {
      mR.a(this.Gd).aK(var1);
   }
}

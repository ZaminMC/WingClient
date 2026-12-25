package net.badlion.a;
import mc.*;


class kO implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final kN Dn;
   kO(kN var1) {
      this.Dn = var1;
   }

   public void av(String var1) {
      kL.a(this.Dn.Dm).setLabel(var1);
   }
}

package net.badlion.a;
import mc.*;


class vk implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final uT PZ;
   vk(uT var1) {
      this.PZ = var1;
   }

   public void av(String var1) {
      uT.a(this.PZ, var1);
      this.PZ.xf();
   }
}

package net.badlion.a;
import mc.*;


class ko implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final kj CK;
   ko(kj var1) {
      this.CK = var1;
   }

   public void av(String var1) {
      kj.a(this.CK).aK(var1);
   }
}

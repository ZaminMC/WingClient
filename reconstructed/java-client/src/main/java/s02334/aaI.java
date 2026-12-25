package net.badlion.a;
import mc.*;


class aaI implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final aaH aTp;
   aaI(aaH var1) {
      this.aTp = var1;
   }

   public void av(String var1) {
      aaz.b(this.aTp.aTn).update(null);
   }
}

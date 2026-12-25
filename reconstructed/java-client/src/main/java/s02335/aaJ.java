package net.badlion.a;
import mc.*;


class aaJ implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final aaH aTp;
   private final aaz.a aTq;
   aaJ(aaH var1, aaz.a var2) {
      this.aTp = var1;
      this.aTq = var2;
   }

   public void av(String var1) {
      this.aTq.setMessage(var1);
      this.aTq.setName(var1);
   }
}

package net.badlion.a;
import mc.*;


class vE implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final vC Qt;
   vE(vC var1) {
      this.Qt = var1;
   }

   public void av(String var1) {
      vC.b(this.Qt, var1);
   }
}

package net.badlion.a;
import mc.*;


import java.util.Locale;

class aao implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final aan aSZ;
   private final aeK aSY;
   aao(aan var1, aeK var2) {
      this.aSZ = var1;
      this.aSY = var2;
   }

   public void av(String var1) {
      try {
         String var2 = var1.replace(" ", "_");
         Vg var3 = net.badlion.clientcommon.util.aW.H(var2.toLowerCase(Locale.ROOT), 0);
         if (!var3.isEmpty()) {
            this.aSY.w(var3);
         }
      } catch (Exception var4) {
      }
   }
}

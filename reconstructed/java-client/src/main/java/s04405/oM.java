package net.badlion.a;
import mc.*;


import java.util.Locale;

class oM implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final oL Jq;
   oM(oL var1) {
      this.Jq = var1;
   }

   public void av(String var1) {
      if (var1.isEmpty()) {
         for (Im var8 : (Iterable<Im>) oL.a(this.Jq)) {
            zI var9 = var8.BC();
            if (var9 != null) {
               var8.bU("skyblock-pages-inventory-item-active");
            }
         }
      } else {
         String var2 = var1.toLowerCase(Locale.ROOT);

         for (Im var4 : (Iterable<Im>) oL.a(this.Jq)) {
            zI var5 = var4.BC();
            if (var5 != null) {
               Vg var6 = var5.BB();
               if (var6.getDisplayName().toLowerCase(Locale.ROOT).contains(var2)) {
                  var4.bT("skyblock-pages-inventory-item-active");
               } else if (var4.getClasses().contains("skyblock-pages-inventory-item-active")) {
                  var4.bU("skyblock-pages-inventory-item-active");
               }
            }
         }
      }
   }
}

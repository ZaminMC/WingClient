package net.badlion.a;
import mc.*;


class ate implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final atd bYw;
   ate(atd var1) {
      this.bYw = var1;
   }

   public void av(String var1) {
      if (!var1.isEmpty()) {
         try {
            int var2 = Integer.parseInt(var1);
            if (var2 <= 0) {
               return;
            }

            this.bYw.bYs.gP(var2);
         } catch (NumberFormatException var3) {
         }
      }
   }
}

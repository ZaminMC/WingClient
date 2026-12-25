package net.badlion.a;
import mc.*;


import com.google.common.io.Files;
import java.io.File;

class HH implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final HE ajD;
   HH(HE var1) {
      this.ajD = var1;
   }

   public void av(String var1) {
      if (!var1.isEmpty()) {
         try {
            File var2 = new File(HE.d(this.ajD).getParent(), var1);
            if (var2.exists()) {
               return;
            }

            this.ajD.aju.xo().remove(this.ajD);
            Files.move(HE.d(this.ajD), var2);
         } catch (Exception var3) {
            HE.qI().error("An error occurred while attemping to rename a folder!", var3);
         }
      }
   }
}

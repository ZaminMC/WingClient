package net.badlion.a;
import mc.*;


import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Set;

class aAp implements Runnable {
   private final aAo cqq;
   private final Set cqp;
   aAp(aAo var1, Set var2) {
      this.cqq = var1;
      this.cqp = var2;
   }

   @Override
   public void run() {
      try (BufferedWriter var1 = net.badlion.clientcommon.util.x.v(aAo.xs())) {
         db.iR.toJson(this.cqp, var1);
      } catch (IOException var14) {
         aAo.eR().error("Failed to save skins", var14);
      }
   }
}

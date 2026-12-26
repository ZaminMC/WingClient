package net.badlion.a;
import mc.*;


import java.util.UUID;

class aiZ implements Runnable {
   private final UUID biX;
   private final String biY;
   aiZ(UUID var1, String var2) {
      this.biX = var1;
      this.biY = var2;
   }

   @Override
   public void run() {
      db.minecraft.k((Wr)null);
      db.getInstance().fI().d(new oG(this.biX, this.biY), true);
   }
}

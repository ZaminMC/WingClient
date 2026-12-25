package net.badlion.a;
import mc.ads;
import mc.cj;
import mc.*;
import mc.adm;


class cA implements Runnable {
   private final cz hZ;
   private final adm hW;
   private final ads hX;
   private final cj hY;
   cA(cz var1, adm var2, ads var3, cj var4) {
      this.hZ = var1;
      this.hW = var2;
      this.hX = var3;
      this.hY = var4;
   }

   @Override
   public void run() {
      this.hW.checkLightForInternal(this.hX, this.hY);
   }
}

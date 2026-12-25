package net.badlion.a;
import mc.*;
import mc.amy;


class cB implements Runnable {
   private final cz hZ;
   private final amy ia;
   private final boolean ib;
   cB(cz var1, amy var2, boolean var3) {
      this.hZ = var1;
      this.ia = var2;
      this.ib = var3;
   }

   @Override
   public void run() {
      this.ia.recheckGapsInternal(this.ib);
   }
}

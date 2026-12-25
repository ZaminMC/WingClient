package net.badlion.a;
import mc.*;


import java.awt.image.BufferedImage;

class aIy implements Runnable {
   private final aIx cBD;
   private final aIM cBC;
   private final BufferedImage cqg;
   aIy(aIx var1, aIM var2, BufferedImage var3) {
      this.cBD = var1;
      this.cBC = var2;
      this.cqg = var3;
   }

   @Override
   public void run() {
      db.jl.e(this.cBC.thumbnailKey, this.cqg);
      this.cBC.thumbnailLoaded = true;
   }
}

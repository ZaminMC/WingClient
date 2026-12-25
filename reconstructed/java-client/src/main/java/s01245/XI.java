package net.badlion.a;
import mc.*;


import java.util.Iterator;

final class XI implements Iterable<XH> {
   private final int aPA;
   private final int aPB;
   private final int aPC;
   private final int aPD;
   private final int aPE;
   private final int aPF;
   XI(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.aPA = var1;
      this.aPB = var2;
      this.aPC = var3;
      this.aPD = var4;
      this.aPE = var5;
      this.aPF = var6;
   }

   @Override
   public Iterator<XH> iterator() {
      return new XJ(this);
   }
}

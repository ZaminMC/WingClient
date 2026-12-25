package net.badlion.a;
import mc.*;


import java.util.Comparator;

class afq implements Comparator<afm> {
   public int compare(java.lang.Object var1, java.lang.Object var2) {
      return this.a((afm)(var1), var2);
   }



   private final afo bbt;
   afq(afo var1) {
      this.bbt = var1;
   }

   public int a(afm var1, afm var2) {
      return Integer.compare(var2.axl().length(), var1.axl().length());
   }
}

package net.badlion.a;
import mc.*;


// $VF: synthetic class
class Mk {
   static final int[] avg = new int[Mj.d.values().length];
   static {
      try {
         avg[Mj.d.MERGED.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         avg[Mj.d.OVERLAY.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}

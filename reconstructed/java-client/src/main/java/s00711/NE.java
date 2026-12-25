package net.badlion.a;
import mc.*;


// $VF: synthetic class
class NE {
   static final int[] aCc = new int[NB.a.values().length];
   static {
      try {
         aCc[NB.a.STRIKE_THROUGH.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         aCc[NB.a.UNDERLINE.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}

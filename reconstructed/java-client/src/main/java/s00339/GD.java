package net.badlion.a;
import mc.*;


// $VF: synthetic class
class GD {
   static final int[] aip = new int[GB.a.values().length];
   static {
      try {
         aip[GB.a.BACKWARDS.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         aip[GB.a.FORWARDS.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}

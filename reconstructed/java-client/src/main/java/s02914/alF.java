package net.badlion.a;
import mc.*;


// $VF: synthetic class
class alF {
   static final int[] buJ = new int[alE.values().length];
   static {
      try {
         buJ[alE.FAILED.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         buJ[alE.CLEARED.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         buJ[alE.COMPLETED.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}

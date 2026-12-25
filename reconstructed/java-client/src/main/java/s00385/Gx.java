package net.badlion.a;
import mc.*;


// $VF: synthetic class
class Gx {
   static final int[] aih = new int[Gw.a.values().length];
   static {
      try {
         aih[Gw.a.FORWARD.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         aih[Gw.a.BACKWARD.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}

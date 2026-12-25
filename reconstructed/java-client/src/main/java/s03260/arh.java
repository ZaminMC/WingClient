package net.badlion.a;
import mc.*;


// $VF: synthetic class
class arh {
   static final int[] bSq = new int[arg.b.values().length];
   static {
      try {
         bSq[arg.b.BAZAAR_INSTA_SELL.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         bSq[arg.b.BAZAAR_SELL_OFFER.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         bSq[arg.b.NPC_SELL.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}

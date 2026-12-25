package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;


import net.badlion.a.Xe;

// $VF: synthetic class
class ar {
   static final int[] bLa = new int[aq.b.RED_WOOL.values().length];
   static final int[] bKZ = new int[aq.d.CORRECT_PANES.values().length];
   static final int[] aNC = new int[Xe.values().length];
   static {
      try {
         aNC[Xe.EAST.ordinal()] = 1;
      } catch (NoSuchFieldError var10) {
      }

      try {
         aNC[Xe.WEST.ordinal()] = 2;
      } catch (NoSuchFieldError var9) {
      }

      try {
         aNC[Xe.DOWN.ordinal()] = 3;
      } catch (NoSuchFieldError var8) {
      }

      try {
         aNC[Xe.UP.ordinal()] = 4;
      } catch (NoSuchFieldError var7) {
      }

      try {
         aNC[Xe.NORTH.ordinal()] = 5;
      } catch (NoSuchFieldError var6) {
      }

      try {
         aNC[Xe.SOUTH.ordinal()] = 6;
      } catch (NoSuchFieldError var5) {
      }

      bLa = new int[aq.values().length];

      try {
         bLa[aq.b.RED_WOOL.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         bLa[aq.b.GREEN_WOOL.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      bKZ = new int[aq.values().length];

      try {
         bKZ[aq.d.CORRECT_PANES.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         bKZ[aq.d.TIMING.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}

package net.badlion.clientcommon.mods.render.mousestrokes;
import mc.*;


// $VF: synthetic class
class b {
   static final int[] ckL = new int[MouseStrokes.DotType.values().length];
   static {
      try {
         ckL[MouseStrokes.DotType.DOT.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ckL[MouseStrokes.DotType.SNAKE.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}

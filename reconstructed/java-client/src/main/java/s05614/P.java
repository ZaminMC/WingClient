package net.badlion.clientcommon.util;
import mc.*;


import org.joml.Quaternionf;

class P extends H<Quaternionf> {
   private final I cDP;
   P(I var1) {
      this.cDP = var1;
   }

   protected Quaternionf bAI() {
      return new Quaternionf();
   }
}

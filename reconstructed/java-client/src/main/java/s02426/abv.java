package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class abv implements net.badlion.clientcommon.util.cx<MutableBoolean> {

   private final abq aUT;
   abv(abq var1) {
      this.aUT = var1;
   }

   public void update(MutableBoolean var1) {
      this.aUT.reloadTextures();
   }
}

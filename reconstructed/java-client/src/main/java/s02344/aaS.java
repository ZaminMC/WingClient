package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class aaS implements net.badlion.clientcommon.util.cx<MutableBoolean> {





   private final aaR aTZ;
   aaS(aaR var1) {
      this.aTZ = var1;
   }

   public void update(MutableBoolean var1) {
      this.aTZ.refreshSettingsPage();
      this.aTZ.reloadTextures();
   }
}

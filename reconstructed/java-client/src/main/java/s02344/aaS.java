package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class aaS implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final aaR aTZ;
   aaS(aaR var1) {
      this.aTZ = var1;
   }

   public void g(MutableBoolean var1) {
      this.aTZ.refreshSettingsPage();
      this.aTZ.reloadTextures();
   }
}

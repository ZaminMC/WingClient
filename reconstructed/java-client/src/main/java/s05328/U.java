package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class U implements net.badlion.clientcommon.util.cx<MutableBoolean> {

   private final T caQ;
   U(T var1) {
      this.caQ = var1;
   }

   public void update(MutableBoolean var1) {
      this.caQ.gk(true);
      this.caQ.refreshSettingsPage();
   }
}

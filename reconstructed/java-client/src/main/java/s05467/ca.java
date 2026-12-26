package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class ca implements net.badlion.clientcommon.util.cx<MutableBoolean> {

   private final bY cdv;
   ca(bY var1) {
      this.cdv = var1;
   }

   public void update(MutableBoolean var1) {
      this.cdv.refreshSettingsPage();
   }
}

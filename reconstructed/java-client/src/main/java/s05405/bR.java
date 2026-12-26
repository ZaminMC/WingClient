package net.badlion.clientcommon.mods.render;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class bR implements net.badlion.clientcommon.util.cx<MutableBoolean> {

   private final bF cdg;
   bR(bF var1) {
      this.cdg = var1;
   }

   public void update(MutableBoolean var1) {
      this.cdg.refreshSettingsPage();
   }
}

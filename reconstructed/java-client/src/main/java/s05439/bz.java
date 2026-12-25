package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.awx;

class bz implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final bw ccB;
   private final awx ccA;
   bz(bw var1, awx var2) {
      this.ccB = var1;
      this.ccA = var2;
   }

   public void av(String var1) {
      try {
         this.ccA.hs(Integer.parseInt(var1));
      } catch (NumberFormatException var3) {
      }
   }
}

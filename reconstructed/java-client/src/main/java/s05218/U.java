package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;


import net.badlion.clientcommon.util.cx;

class U implements cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final Q bIM;
   U(Q var1) {
      this.bIM = var1;
   }

   public void av(String var1) {
      Q.b(this.bIM);
   }
}

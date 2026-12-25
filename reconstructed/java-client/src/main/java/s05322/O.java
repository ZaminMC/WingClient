package net.badlion.clientcommon.mods.render;
import mc.*;


import java.util.Date;

class O extends net.badlion.a.aug {
   private final M caL;
   O(M var1) {
      this.caL = var1;
   }

   @Override
   public String getText() {
      return M.bdN().format(new Date());
   }
}

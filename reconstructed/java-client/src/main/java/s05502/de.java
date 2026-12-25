package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.gp;

class de implements net.badlion.clientcommon.util.cx<String> {
   public void update(String var1) {
      this.av(var1);
   }
   public void update(Object var1) {
      this.av((String)var1);
   }

   private final db ceO;
   de(db var1) {
      this.ceO = var1;
   }

   public void av(String var1) {
      db.a(this.ceO, var1);
      db.a(this.ceO, new gp(var1));
   }
}

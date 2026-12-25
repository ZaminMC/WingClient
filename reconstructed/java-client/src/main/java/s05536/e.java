package net.badlion.clientcommon.mods.render.mousestrokes;
import mc.*;


import net.badlion.a.db;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class e implements cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final MouseStrokes ckN;
   e(MouseStrokes var1) {
      this.ckN = var1;
   }

   public void g(MutableBoolean var1) {
      db.jn.clearCache();
   }
}

package net.badlion.clientcommon.mods.render.mousestrokes;
import mc.*;


import net.badlion.clientcommon.util.cx;

class f implements cx<MouseStrokes.DotType> {
   public void update(DotType var1) {
      this.a(var1);
   }
   public void update(Object var1) {
      this.a((DotType)var1);
   }

   private final MouseStrokes ckN;
   f(MouseStrokes var1) {
      this.ckN = var1;
   }

   public void a(MouseStrokes.DotType var1) {
      MouseStrokes.a(this.ckN, var1);
   }
}

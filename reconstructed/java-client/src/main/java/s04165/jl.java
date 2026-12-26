package net.badlion.a;
import mc.*;


class jl implements net.badlion.clientcommon.util.cx<Boolean> {





   private final je BD;
   private final aDt BG;
   private final Bu BH;
   jl(je var1, aDt var2, Bu var3) {
      this.BD = var1;
      this.BG = var2;
      this.BH = var3;
   }

   public void update(Boolean var1) {
      for (Bu var3 : this.BD.BB) {
         var3.setSelected(false);
      }

      this.BD.BC = this.BG;
      this.BH.setSelected(true);
   }
}

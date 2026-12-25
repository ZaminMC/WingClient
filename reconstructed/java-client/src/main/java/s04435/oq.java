package net.badlion.a;
import mc.*;


class oq implements net.badlion.clientcommon.util.cx<gm> {
   public void update(gm var1) {
      this.d(var1);
   }
   public void update(Object var1) {
      this.d((gm)var1);
   }

   private final on HP;
   private final Ay HO;
   oq(on var1, Ay var2) {
      this.HP = var1;
      this.HO = var2;
   }

   public void d(gm var1) {
      this.HO.bj(!var1.mn());
   }
}

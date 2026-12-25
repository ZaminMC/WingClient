package net.badlion.a;
import mc.*;


class kt implements net.badlion.clientcommon.util.cx<Integer> {
   public void update(Integer var1) {
      this.b(var1);
   }
   public void update(Object var1) {
      this.b((Integer)var1);
   }

   private final kr CN;
   kt(kr var1) {
      this.CN = var1;
   }

   public void b(Integer var1) {
      this.CN.am(var1);
      db.getInstance().fI().zW();
   }
}

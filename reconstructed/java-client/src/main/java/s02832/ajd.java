package net.badlion.a;
import mc.*;


class ajd implements net.badlion.clientcommon.util.cx<String[]> {
   public void update(String[] var1) {
      this.o(var1);
   }
   public void update(Object var1) {
      this.o((String[])var1);
   }

   public void o(String[] var1) {
      db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCw();
   }
}

package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.nc;
import net.badlion.a.yM;
import org.apache.commons.lang3.mutable.MutableBoolean;

class ak implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   public void update(MutableBoolean var1) {
      this.g(var1);
   }
   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }

   private final Z cba;
   ak(Z var1) {
      this.cba = var1;
   }

   public void g(MutableBoolean var1) {
      Z.e(this.cba).update(null);
      yM var2 = net.badlion.a.db.getInstance().fI().r(nc.rb());
      if (var2 != null) {
         ((nc)var2).d(this.cba);
      }
   }
}

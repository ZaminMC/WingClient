package net.badlion.a;
import mc.*;


final class YZ implements net.badlion.clientcommon.util.cx<Boolean> {
   public void update(Boolean var1) {
      this.f(var1);
   }
   public void update(Object var1) {
      this.f((Boolean)var1);
   }

   public void f(Boolean var1) {
      yM var2 = db.getInstance().fI().r(nc.rb());
      if (var2 instanceof nc) {
         ((nc)var2).d(((nc)var2).sm());
      }
   }
}

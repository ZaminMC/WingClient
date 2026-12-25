package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class RY implements Ui<RC.a> {


   public void onChange(net.badlion.a.RC.a var1) {
      this.a(var1);
   }
   public void onChange(Object var1) {
      this.a((net.badlion.a.RC.a)var1);
   }

   public void a(@Nullable RC.a var1) {
      db.getInstance().fK().k("ofMipmapType", var1.ordinal());
   }
}

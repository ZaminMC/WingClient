package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.PP;
import net.badlion.a.Ui;
import org.jetbrains.annotations.Nullable;

class aI implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   private final aB cby;
   private final PP aJz;
   aI(aB var1, PP var2) {
      this.cby = var1;
      this.aJz = var2;
   }

   public void dx(@Nullable String var1) {
      this.aJz.d(null);
   }
}

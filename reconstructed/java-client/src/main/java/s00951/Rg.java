package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Rg implements Ui<String> {
   public void onChange(String var1) {
      this.dx(var1);
   }
   public void onChange(Object var1) {
      this.dx((String)var1);
   }

   public void dx(@Nullable String var1) {
      if (!"Current".equals(var1) && !"Unknown".equals(var1)) {
         db.minecraft.dL(var1);
      } else {
         db.minecraft.dL(null);
      }
   }
}

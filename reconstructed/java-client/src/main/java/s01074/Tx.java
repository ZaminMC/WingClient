package net.badlion.a;
import mc.*;


import java.io.File;
import org.jetbrains.annotations.Nullable;

class Tx implements Ui<String> {
   public void onChange(java.lang.Object var1) {
      this.dx((String)(var1));
   }



   private final Tr aKk;
   Tx(Tr var1) {
      this.aKk = var1;
   }

   public void dx(@Nullable String var1) {
      db.minecraft.k(new File(db.minecraft.UE(), "shaderpacks"));
   }
}

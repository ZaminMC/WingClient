package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.Arrays;
import org.jetbrains.annotations.Nullable;

final class Sc implements Ui<Float> {
   public void onChange(Float var1) {
      this.d(var1);
   }
   public void onChange(Object var1) {
      this.d((Float)var1);
   }

   public void d(@Nullable Float var1) {
      ArrayList var2 = new ArrayList<>(Arrays.asList(0.0F, 2.0F, 4.0F, 6.0F, 8.0F, 12.0F, 16.0F));
      int var3 = var2.indexOf(var1);
      if (var3 == -1) {
         var3 = 0;
      }

      db.getInstance().fK().k("ofAaLevel", var3);
   }
}

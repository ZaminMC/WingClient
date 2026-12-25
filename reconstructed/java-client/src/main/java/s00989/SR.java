package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class SR implements Ui<Float> {
   public void onChange(java.lang.Object var1) {
      this.d((Float)(var1));
   }



   public void d(@Nullable Float var1) {
      db.getInstance().fK().k("ofAoLevel", var1 / 100.0F);
   }
}

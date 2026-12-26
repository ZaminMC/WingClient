package net.badlion.a;
import mc.*;


import org.jetbrains.annotations.Nullable;

final class Re implements Ui<Boolean> {





   public void onChange(@Nullable Boolean var1) {
      if (var1 != null) {
         db.getInstance().fK().k("ofWeather", var1);
      }
   }
}
